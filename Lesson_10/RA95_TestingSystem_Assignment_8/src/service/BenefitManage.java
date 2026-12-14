package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import entities.Benefit;
import entities.TelephoneConsultant;
import entities.Voucher;
import utils.ConsoleInput;
import utils.Validator;

public class BenefitManage {
	private static final int REPORT_MIN_DURATION = 10;

	private final List<Benefit> benefits = new ArrayList<>();

	// a. Input data
	public void addBenefit() {
		System.out.println("---Add Benefit---");
		int type;
		while (true) {
			type = ConsoleInput.inputInt("Loại benefit (1: Voucher, 2: Telephone Consultant): ");
			if (type == 1 || type == 2) {
				break;
			}
			System.out.println("Chỉ được chọn 1 hoặc 2!");
		}
		if (type == 1) {
			Voucher voucher = new Voucher();
			voucher.input();
			voucher.setCode(inputUniqueCode());
			benefits.add(voucher);
		} else {
			TelephoneConsultant consultant = new TelephoneConsultant();
			consultant.input();
			benefits.add(consultant);
		}
		System.out.println("Add benefit thành công!");
	}

	private String inputUniqueCode() {
		while (true) {
			String code = ConsoleInput.inputString("Code (6 ký tự gồm chữ và số): ");
			if (!Validator.isValidCode(code)) {
				System.out.println("Code phải gồm đúng 6 ký tự, có cả chữ và số!");
			} else if (findVoucherByCode(code) != null) {
				System.out.println("Code đã tồn tại!");
			} else {
				return code;
			}
		}
	}

	// b. Update voucher by code: nhập lại thông tin voucher, giữ nguyên code
	public void updateVoucherByCode() {
		System.out.println("---Update Voucher by code---");
		String code = ConsoleInput.inputString("Enter Voucher code: ");
		Voucher voucher = findVoucherByCode(code);
		if (voucher == null) {
			System.out.println("Không tìm thấy voucher có code = " + code);
			return;
		}
		voucher.input();
		System.out.println("Update voucher thành công: " + voucher);
	}

	public Voucher findVoucherByCode(String code) {
		for (Benefit benefit : benefits) {
			if (benefit instanceof Voucher voucher && voucher.getCode() != null
					&& voucher.getCode().equalsIgnoreCase(code)) {
				return voucher;
			}
		}
		return null;
	}

	// c. Remove expired benefit
	public int removeExpiredBenefits(LocalDate today) {
		System.out.println("---Remove expired Benefit---");
		int before = benefits.size();
		benefits.removeIf(benefit -> benefit.isExpired(today));
		int removed = before - benefits.size();
		System.out.println("Đã xóa " + removed + " benefit hết hạn.");
		return removed;
	}

	// d. Telephone Consultant Report
	public List<TelephoneConsultant> telephoneConsultantReport(LocalDate today) {
		System.out.println("---Telephone Consultant Report---");
		List<TelephoneConsultant> report = new ArrayList<>();
		for (Benefit benefit : benefits) {
			if (benefit instanceof TelephoneConsultant consultant && consultant.isAvailable(today)
					&& consultant.getDuration() > REPORT_MIN_DURATION) {
				report.add(consultant);
				System.out.println(consultant);
			}
		}
		if (report.isEmpty()) {
			System.out.println("Không có Telephone Consultant nào thỏa mãn.");
		}
		return report;
	}

	public List<Benefit> getBenefits() {
		return new ArrayList<>(benefits);
	}
}
