package entities;

import utils.ConsoleInput;
import utils.Validator;

public class Voucher extends Benefit {
	private String displayFormat;
	private String code;

	@Override
	public void input() {
		super.input();
		inputDisplayFormat();
	}

	public void inputDisplayFormat() {
		while (true) {
			String value = ConsoleInput.inputString("Display format (QRCODE, BARCODE, ORIGINAL): ");
			if (Validator.isValidDisplayFormat(value)) {
				displayFormat = value.toUpperCase();
				return;
			}
			System.out.println("Display format chỉ nhận QRCODE, BARCODE hoặc ORIGINAL!");
		}
	}

	public String getDisplayFormat() {
		return displayFormat;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Override
	public String toString() {
		return super.toString() + ",    displayFormat: " + displayFormat + ",    code: " + code;
	}
}
