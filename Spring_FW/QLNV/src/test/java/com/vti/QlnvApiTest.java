package com.vti;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasKey;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import com.vti.config.security.JwtService;
import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.entity.Position;
import com.vti.entity.PositionName;
import com.vti.entity.Role;
import com.vti.repository.IAccountRepository;
import com.vti.repository.IDepartmentRepository;
import com.vti.repository.IPositionRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class QlnvApiTest {
	private static final String ACCOUNTS = "/api/v1/accounts";
	private static final String DEPARTMENTS = "/api/v1/departments";
	private static final String POSITIONS = "/api/v1/positions";

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private IAccountRepository accountRepository;
	@Autowired
	private IDepartmentRepository departmentRepository;
	@Autowired
	private IPositionRepository positionRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtService jwtService;

	private Department sale;
	private Department empty;
	private Position dev;
	private Position pm;
	private Account admin;
	private Account user;

	/** 7 account: admin1 (Kỹ thuật, Dev), member1..member6 (Sale, PM, tạo ngày 01..06/03/2020). */
	@BeforeEach
	void setUp() {
		accountRepository.deleteAll();
		departmentRepository.deleteAll();
		positionRepository.deleteAll();
		Department tech = departmentRepository.save(new Department("Kỹ thuật"));
		sale = departmentRepository.save(new Department("Sale"));
		empty = departmentRepository.save(new Department("Phòng trống"));
		dev = positionRepository.save(new Position(PositionName.Dev));
		pm = positionRepository.save(new Position(PositionName.PM));
		String password = passwordEncoder.encode("123456");
		admin = save("admin1", tech, dev, Role.ADMIN, LocalDateTime.of(2021, 1, 1, 8, 0), password);
		for (int i = 1; i <= 6; i++) {
			user = save("member" + i, sale, pm, Role.USER, LocalDateTime.of(2020, 3, i, 15, 30), password);
		}
	}

	private Account save(String username, Department department, Position position, Role role, LocalDateTime date,
			String password) {
		Account account = new Account();
		account.setUsername(username);
		account.setEmail(username + "@gmail.com");
		account.setFullname("Fullname " + username);
		account.setDepartment(department);
		account.setPosition(position);
		account.setRole(role);
		account.setCreateDate(date);
		account.setPassword(password);
		return accountRepository.save(account);
	}

	private ResultActions asAdmin(MockHttpServletRequestBuilder request) throws Exception {
		return mockMvc.perform(request.with(httpBasic("admin1", "123456")));
	}

	private ResultActions asAdmin(MockHttpServletRequestBuilder request, String json) throws Exception {
		return asAdmin(request.contentType(MediaType.APPLICATION_JSON).content(json));
	}

	private String accountJson(String email, String username, String department) {
		return """
				{"email": "%s", "username": "%s", "fullname": "Nguyễn Văn A", "password": "123456",
				 "positionId": %d, "createDate": "2024-01-02", %s}
				""".formatted(email, username, dev.getId(), department);
	}

	// Day 1

	@Test
	void hello() throws Exception {
		mockMvc.perform(get("/api/v1/hello")).andExpect(content().string("Hello World"));
		mockMvc.perform(get("/api/v1/hello/greet").param("name", "Vinh")).andExpect(content().string("Hello Vinh"));
	}

	// Day 3+4

	@Test
	void departmentCrud() throws Exception {
		asAdmin(post(DEPARTMENTS), "{\"name\": \" Đào tạo \"}").andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Đào tạo"));
		asAdmin(post(DEPARTMENTS), "{\"name\": \"Sale\"}").andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.name").value("Tên phòng ban đã tồn tại"));
		asAdmin(put(DEPARTMENTS + "/" + sale.getId()), "{\"name\": \"Sale\"}").andExpect(status().isOk());
		asAdmin(put(DEPARTMENTS + "/" + sale.getId()), "{\"name\": \"Kỹ thuật\"}").andExpect(status().isBadRequest());
		asAdmin(put(DEPARTMENTS + "/" + sale.getId()), "{\"name\": \"Bán hàng\"}").andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Bán hàng"));
		asAdmin(put(DEPARTMENTS + "/99999"), "{\"name\": \"X\"}").andExpect(status().isNotFound());
	}

	@Test
	void deleteDepartmentCascadesToAccounts() throws Exception {
		asAdmin(delete(DEPARTMENTS + "/" + sale.getId())).andExpect(status().isNoContent());
		assertFalse(departmentRepository.existsById(sale.getId()));
		assertEquals(1, accountRepository.count());
	}

	@Test
	void positions() throws Exception {
		asAdmin(get(POSITIONS)).andExpect(jsonPath("$[*].name", contains("Dev", "PM")));
		asAdmin(delete(POSITIONS + "/" + pm.getId())).andExpect(status().isNoContent());
		assertEquals(1, accountRepository.count());
		asAdmin(delete(POSITIONS + "/99999")).andExpect(status().isNotFound());
	}

	@Test
	void getAccountById() throws Exception {
		asAdmin(get(ACCOUNTS + "/" + user.getId())).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(user.getId()))
				.andExpect(jsonPath("$.username").value("member6"))
				.andExpect(jsonPath("$.departmentId").value(sale.getId()))
				.andExpect(jsonPath("$.departmentName").value("Sale"))
				.andExpect(jsonPath("$.positionId").value(pm.getId()))
				.andExpect(jsonPath("$.positionName").value("PM"))
				.andExpect(jsonPath("$.createDate").value("2020-03-06 15:30:00"))
				.andExpect(jsonPath("$.password").doesNotExist());
		asAdmin(get(ACCOUNTS + "/99999")).andExpect(status().isNotFound());
	}

	@Test
	void deleteAccountKeepsDepartment() throws Exception {
		asAdmin(delete(ACCOUNTS + "/" + user.getId())).andExpect(status().isNoContent());
		assertFalse(accountRepository.existsById(user.getId()));
		assertTrue(departmentRepository.existsById(sale.getId()));
		assertEquals(6, accountRepository.count());
		asAdmin(delete(ACCOUNTS + "/" + user.getId())).andExpect(status().isNotFound());
	}

	// Day 5

	@Test
	void pagingAndSort() throws Exception {
		asAdmin(get(ACCOUNTS + "?page=2&size=5&sort=username,desc"))
				.andExpect(jsonPath("$.content[*].username", contains("member1", "admin1")))
				.andExpect(jsonPath("$.page").value(2))
				.andExpect(jsonPath("$.totalElements").value(7))
				.andExpect(jsonPath("$.totalPages").value(2));
		asAdmin(get(ACCOUNTS + "?sort=department.name,asc&sort=createDate,desc"))
				.andExpect(jsonPath("$.content[0].username").value("admin1"))
				.andExpect(jsonPath("$.content[1].username").value("member6"));
		asAdmin(get(DEPARTMENTS + "?sort=name,desc")).andExpect(jsonPath("$.content[0].name").value("Sale"));
	}

	@Test
	void searchAndFilter() throws Exception {
		asAdmin(get(ACCOUNTS).param("search", "kỹ thuật")).andExpect(jsonPath("$.totalElements").value(1));
		asAdmin(get(ACCOUNTS).param("search", "member3@")).andExpect(jsonPath("$.totalElements").value(1));
		// _ phải được hiểu là dấu _ thật, không phải ký tự đại diện
		asAdmin(get(ACCOUNTS).param("search", "member_")).andExpect(jsonPath("$.totalElements").value(0));
		asAdmin(get(ACCOUNTS + "?positionName=PM&departmentId=" + sale.getId()))
				.andExpect(jsonPath("$.totalElements").value(6));
		asAdmin(get(ACCOUNTS + "?role=ADMIN")).andExpect(jsonPath("$.totalElements").value(1));
		asAdmin(get(ACCOUNTS + "?minCreateDate=2020-03-02&maxCreateDate=2020-03-04"))
				.andExpect(jsonPath("$.content[*].username", contains("member2", "member3", "member4")));
		asAdmin(get(DEPARTMENTS + "?hasAccount=false"))
				.andExpect(jsonPath("$.content[*].id", contains(empty.getId())));
		asAdmin(get(DEPARTMENTS + "?hasAccount=true&search=sale"))
				.andExpect(jsonPath("$.content[*].id", contains(sale.getId())));
	}

	// Day 6

	@Test
	void listParamsAreValidated() throws Exception {
		for (String query : new String[] { "page=0", "page=", "page=abc", "size=4", "size=21", "search=a%25",
				"search=" + "a".repeat(51), "positionName=CEO", "departmentId=0", "sort=password", "sort=id,abc",
				"minCreateDate=2024-02-01&maxCreateDate=2024-01-01", "minCreateDate=01/02/2024" }) {
			mockMvc.perform(get(java.net.URI.create(ACCOUNTS + "?" + query)).with(httpBasic("admin1", "123456")))
					.andExpect(result -> assertEquals(400, result.getResponse().getStatus(), query))
					.andExpect(jsonPath("$.errors").isNotEmpty());
		}
	}

	@Test
	void createAccountInExistingOrNewDepartment() throws Exception {
		asAdmin(post(ACCOUNTS), accountJson("a@vti.com", "nguyenvana", "\"departmentId\": " + sale.getId()))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.departmentName").value("Sale"))
				.andExpect(jsonPath("$.role").value("USER"))
				.andExpect(jsonPath("$.createDate").value("2024-01-02 00:00:00"));
		asAdmin(post(ACCOUNTS), accountJson("b@vti.com", "nguyenvanb", "\"departmentName\": \"Pháp chế\""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.departmentName").value("Pháp chế"));
		assertTrue(departmentRepository.existsByName("Pháp chế"));
		// password được mã hóa và đăng nhập được
		mockMvc.perform(get("/api/v1/login").with(httpBasic("nguyenvana", "123456"))).andExpect(status().isOk());
	}

	@Test
	void createAccountRejectsBadInput() throws Exception {
		asAdmin(post(ACCOUNTS), """
				{"email": "abc", "username": "abc", "fullname": "   ", "createDate": "%s"}
				""".formatted(LocalDate.now().plusDays(1))).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors", hasKey("email")))
				.andExpect(jsonPath("$.errors", hasKey("username")))
				.andExpect(jsonPath("$.errors", hasKey("fullname")))
				.andExpect(jsonPath("$.errors", hasKey("password")))
				.andExpect(jsonPath("$.errors", hasKey("department")))
				.andExpect(jsonPath("$.errors", hasKey("positionId")))
				.andExpect(jsonPath("$.errors", hasKey("createDate")));
		asAdmin(post(ACCOUNTS), accountJson("admin1@gmail.com", "admin1", "\"departmentId\": 99999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors", hasKey("email")))
				.andExpect(jsonPath("$.errors", hasKey("username")))
				.andExpect(jsonPath("$.errors", hasKey("departmentId")));
		asAdmin(post(ACCOUNTS), accountJson("c@vti.com", "nguyenvanc", "\"departmentName\": \"Sale\""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors", hasKey("departmentName")));
		asAdmin(post(ACCOUNTS), accountJson("c@vti.com", "nguyenvanc",
				"\"departmentName\": \"Mới\", \"departmentId\": " + sale.getId())).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors", hasKey("department")));
		assertEquals(7, accountRepository.count());
		assertEquals(3, departmentRepository.count());
	}

	@Test
	void updateAccount() throws Exception {
		String url = ACCOUNTS + "/" + user.getId();
		// giữ nguyên email, username của chính mình thì không bị báo trùng; không gửi password thì giữ cái cũ
		asAdmin(put(url), """
				{"email": "member6@gmail.com", "username": "member6", "fullname": "Tên mới",
				 "departmentId": %d, "positionId": %d}
				""".formatted(empty.getId(), dev.getId())).andExpect(status().isOk())
				.andExpect(jsonPath("$.fullname").value("Tên mới"))
				.andExpect(jsonPath("$.departmentName").value("Phòng trống"))
				.andExpect(jsonPath("$.positionName").value("Dev"))
				.andExpect(jsonPath("$.createDate").value("2020-03-06 15:30:00"));
		mockMvc.perform(get("/api/v1/login").with(httpBasic("member6", "123456"))).andExpect(status().isOk());

		String duplicated = accountJson("admin1@gmail.com", "member6", "\"departmentId\": " + sale.getId());
		asAdmin(put(url), duplicated).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.email").value("Email đã tồn tại"));
		asAdmin(put(ACCOUNTS + "/99999"), duplicated).andExpect(status().isNotFound());
	}

	// Day 7

	@Test
	void errorsShareOneFormat() throws Exception {
		expectError(asAdmin(get("/api/v1/hello/greet")), 400, "Thiếu tham số: name");
		expectError(asAdmin(get(ACCOUNTS + "/abc")), 400, "Tham số id sai kiểu dữ liệu: abc");
		expectError(asAdmin(get("/api/v1/khongco")), 404, "Không tìm thấy URL này");
		expectError(asAdmin(patch(ACCOUNTS)), 405, "URL này không hỗ trợ method PATCH");
		expectError(asAdmin(post(DEPARTMENTS), "{sai json"), 400,
				"Body không đúng định dạng JSON hoặc có trường sai kiểu dữ liệu");
		expectError(asAdmin(post(DEPARTMENTS).contentType(MediaType.TEXT_PLAIN).content("abc")), 415,
				"Không hỗ trợ Content-Type: text/plain;charset=UTF-8");
		expectError(mockMvc.perform(get(ACCOUNTS)), 401, "Bạn cần đăng nhập để dùng API này");
		expectError(mockMvc.perform(get(ACCOUNTS).with(httpBasic("admin1", "sai"))), 401,
				"Username hoặc password không đúng");
		expectError(mockMvc.perform(delete(ACCOUNTS + "/1").with(httpBasic("member1", "123456"))), 403,
				"Bạn không có quyền thực hiện chức năng này");
	}

	private void expectError(ResultActions result, int status, String message) throws Exception {
		result.andExpect(status().is(status))
				.andExpect(jsonPath("$.timestamp").exists())
				.andExpect(jsonPath("$.status").value(status))
				.andExpect(jsonPath("$.error").exists())
				.andExpect(jsonPath("$.message").value(message))
				.andExpect(jsonPath("$.path").exists())
				.andExpect(jsonPath("$.errors").exists());
	}

	@Test
	void userCanOnlyRead() throws Exception {
		mockMvc.perform(get(ACCOUNTS).with(httpBasic("member1", "123456"))).andExpect(status().isOk());
		mockMvc.perform(post(DEPARTMENTS).with(httpBasic("member1", "123456"))
				.contentType(MediaType.APPLICATION_JSON).content("{\"name\": \"X\"}")).andExpect(status().isForbidden());
	}

	@Test
	void jwtLogin() throws Exception {
		mockMvc.perform(post("/api/v1/login").contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\": \"admin1\", \"password\": \"123456\"}")).andExpect(status().isOk())
				.andExpect(jsonPath("$.token").isNotEmpty())
				.andExpect(jsonPath("$.expiresInSeconds").value(3600));
		expectError(mockMvc.perform(post("/api/v1/login").contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\": \"admin1\", \"password\": \"sai\"}")), 401, "Username hoặc password không đúng");

		String token = jwtService.createToken("admin1");
		mockMvc.perform(get("/api/v1/login").header("Authorization", "Bearer " + token)).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(admin.getId()));
		mockMvc.perform(delete(ACCOUNTS + "/" + user.getId()).header("Authorization", "Bearer " + token))
				.andExpect(status().isNoContent());
		// member6 vừa bị xóa: token còn hạn cũng không dùng được nữa
		expectError(bearer(jwtService.createToken("member6")), 401, "Tài khoản của token này không còn tồn tại");
		expectError(bearer(token + "x"), 401, "Token không hợp lệ");
		String otherKey = "mot-secret-khac-dai-hon-32-ky-tu-de-test";
		expectError(bearer(new JwtService(otherKey, 60).createToken("admin1")), 401, "Token không hợp lệ");
	}

	@Test
	void expiredJwt() {
		JwtService expired = new JwtService("", -1);
		Exception e = org.junit.jupiter.api.Assertions.assertThrows(Exception.class,
				() -> expired.getUsername(expired.createToken("admin1")));
		assertEquals("Token đã hết hạn, hãy đăng nhập lại", e.getMessage());
	}

	private ResultActions bearer(String token) throws Exception {
		return mockMvc.perform(get(ACCOUNTS).header("Authorization", "Bearer " + token));
	}
}
