package com.vti.entity.exercise1;

// Question 8: chỉ cho phép khởi tạo tối đa Configs.SO_LUONG_HINH_TOI_DA hình
public abstract class HinhHoc {
	private static int soLuongHinh;

	protected HinhHoc() throws HinhHocException {
		if (soLuongHinh >= Configs.SO_LUONG_HINH_TOI_DA) {
			throw new HinhHocException("Số lượng hình tối đa là: " + Configs.SO_LUONG_HINH_TOI_DA);
		}
		soLuongHinh++;
	}

	public abstract double tinhChuVi();

	public abstract double tinhDienTich();

	public static int getSoLuongHinh() {
		return soLuongHinh;
	}
}
