# Assignment Day 02 - SOLID, DI và IoC

Ví dụ lấy từ chính dự án `QLNV` trong folder này.

## Question 1: 5 nguyên lý SOLID

SOLID là 5 nguyên lý thiết kế hướng đối tượng, mục đích là để code dễ sửa, dễ mở rộng và dễ test.

| Chữ | Nguyên lý | Nói ngắn gọn |
|---|---|---|
| S | Single Responsibility | Mỗi class chỉ có 1 lý do để thay đổi |
| O | Open/Closed | Thêm tính năng bằng cách viết thêm code, hạn chế sửa code đang chạy đúng |
| L | Liskov Substitution | Thay class cha bằng class con thì chương trình vẫn đúng |
| I | Interface Segregation | Nhiều interface nhỏ tốt hơn 1 interface lớn |
| D | Dependency Inversion | Phụ thuộc vào abstraction (interface), không phụ thuộc vào class cụ thể |

### S - Single Responsibility
Một class chỉ đảm nhận 1 nhiệm vụ. Nếu 1 class vừa nhận request, vừa kiểm tra nghiệp vụ, vừa viết SQL thì đổi bất kỳ phần nào cũng phải sửa nó.

Trong QLNV: `AccountController` chỉ nhận request và trả response, `AccountService` xử lý nghiệp vụ, `IAccountRepository` làm việc với database. Đây cũng là lý do dùng mô hình 3 layer.

### O - Open/Closed
Class nên mở để mở rộng, đóng để sửa đổi.

```java
// Chưa tốt: thêm loại thưởng mới là phải sửa hàm này
double bonus(String type, double salary) {
	if (type.equals("Dev")) return salary * 0.1;
	if (type.equals("PM")) return salary * 0.2;
	return 0;
}

// Tốt hơn: thêm loại mới bằng 1 class mới, không đụng tới code cũ
interface BonusPolicy { double bonus(double salary); }
class DevBonus implements BonusPolicy { public double bonus(double salary) { return salary * 0.1; } }
class PmBonus implements BonusPolicy { public double bonus(double salary) { return salary * 0.2; } }
```

### L - Liskov Substitution
Class con phải giữ đúng những gì class cha cam kết. Ví dụ vi phạm: `Bird` có hàm `fly()`, `Penguin extends Bird` nhưng `fly()` lại ném exception. Code đang gọi `bird.fly()` sẽ hỏng khi nhận vào `Penguin`. Cách sửa: tách `FlyingBird` riêng, `Penguin` chỉ kế thừa `Bird`.

### I - Interface Segregation
Không bắt class implement những hàm nó không dùng. Ví dụ `Worker` có `work()` và `eat()` thì class `Robot` buộc phải viết `eat()` rỗng. Nên tách thành `Workable` và `Eatable`.

Trong QLNV: `IPositionService` chỉ có 2 hàm xem và xóa. Nếu gộp chung 1 interface CRUD cho cả 3 bảng thì `PositionService` phải viết thừa hàm create và update.

### D - Dependency Inversion
Module cấp cao không phụ thuộc trực tiếp vào module cấp thấp, cả 2 cùng phụ thuộc vào abstraction.

Trong QLNV: `AccountController` khai báo `IAccountService`, không khai báo `AccountService`. Đổi cách cài đặt service thì controller không phải sửa.

## Question 2: IoC và DI

### IoC (Inversion of Control - đảo ngược điều khiển)
Bình thường class tự `new` những object nó cần, tức là tự điều khiển việc tạo object. Với IoC, việc tạo, kết nối và quản lý vòng đời object được giao cho bên ngoài. Trong Spring, bên ngoài đó là **IoC Container** (`ApplicationContext`), object do nó quản lý gọi là **bean**.

IoC là nguyên lý, còn DI là 1 cách để thực hiện nguyên lý đó.

### DI (Dependency Injection - tiêm phụ thuộc)
Class chỉ khai báo nó cần gì, container sẽ đưa vào.

```java
// Không dùng DI: controller dính chặt vào AccountService, khó thay và khó test
public class AccountController {
	private IAccountService accountService = new AccountService();
}

// Dùng DI: Spring tìm bean kiểu IAccountService rồi truyền vào constructor
@RestController
public class AccountController {
	private final IAccountService accountService;

	public AccountController(IAccountService accountService) {
		this.accountService = accountService;
	}
}
```

### 3 cách inject trong Spring

| Cách | Ví dụ | Nhận xét |
|---|---|---|
| Constructor | Như đoạn code trên | Nên dùng. Field để được `final`, thiếu dependency là báo lỗi ngay lúc khởi động, viết test chỉ cần `new` |
| Setter | `@Autowired` trên hàm set | Dùng cho dependency không bắt buộc |
| Field | `@Autowired` trên field | Ngắn nhưng không để `final` được và khó test khi không có Spring |

Từ Spring 4.3, class chỉ có 1 constructor thì không cần ghi `@Autowired`. QLNV dùng cách này ở mọi class.

### Spring làm gì khi chạy QLNV
1. `@SpringBootApplication` quét package `com.vti` và các package con.
2. Gặp `@RestController`, `@Service`, `@Configuration` thì tạo bean. Interface kế thừa `JpaRepository` được Spring Data tự tạo class cài đặt.
3. Nhìn constructor để biết bean nào cần bean nào, rồi tạo theo thứ tự: repository, service, controller.
4. Mặc định mỗi bean là singleton: cả ứng dụng dùng chung 1 object. Vì vậy không lưu dữ liệu riêng của từng request vào field của service.

Nếu có 2 bean cùng kiểu, Spring không biết chọn cái nào và báo lỗi. Khi đó dùng `@Primary` hoặc `@Qualifier("tênBean")`. Trong QLNV, `WebSecurityConfiguration` dùng `@Qualifier("handlerExceptionResolver")` vì có nhiều bean kiểu `HandlerExceptionResolver`.

### Lợi ích
- Các class ít phụ thuộc nhau, đổi cách cài đặt không ảnh hưởng nơi sử dụng.
- Dễ viết unit test vì truyền được object giả (mock).
- Cấu hình và vòng đời của object nằm ở 1 chỗ.

### Phân biệt nhanh khi phỏng vấn
- **Dependency Inversion (chữ D)**: nguyên lý thiết kế, nói về việc phụ thuộc vào interface.
- **IoC**: nguyên lý, nói về việc ai là người điều khiển việc tạo object.
- **DI**: kỹ thuật cụ thể để làm IoC, bằng cách truyền dependency từ ngoài vào.

## Question 3: Hoàn thiện bài tập Day 1
Xem project `QLNV`: cấu trúc 3 layer và `HelloController`.
