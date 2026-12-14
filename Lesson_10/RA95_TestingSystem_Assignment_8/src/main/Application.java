package main;

import java.time.LocalDate;

import service.BenefitManage;
import utils.ConsoleInput;

public class Application {
	public static void main(String[] args) {
		BenefitManage manage = new BenefitManage();
		while (true) {
			System.out.println("Benefit management:");
			System.out.println("1. Add Benefit");
			System.out.println("2. Update voucher by code");
			System.out.println("3. Remove expired Benefit");
			System.out.println("4. Telephone Consultant Report");
			System.out.println("5. Exit");
			int choice = ConsoleInput.inputInt("Enter your choice: ");
			switch (choice) {
			case 1 -> manage.addBenefit();
			case 2 -> manage.updateVoucherByCode();
			case 3 -> manage.removeExpiredBenefits(LocalDate.now());
			case 4 -> manage.telephoneConsultantReport(LocalDate.now());
			case 5 -> {
				System.out.println("Bye!");
				return;
			}
			default -> System.out.println("Chỉ được chọn từ 1 tới 5!");
			}
		}
	}
}
