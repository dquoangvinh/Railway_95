package com.vti.entity.exercise1;

public class HinhChuNhat extends HinhHoc {
	private final double chieuDai;
	private final double chieuRong;

	public HinhChuNhat(double chieuDai, double chieuRong) throws HinhHocException {
		super();
		this.chieuDai = chieuDai;
		this.chieuRong = chieuRong;
	}

	@Override
	public double tinhChuVi() {
		return 2 * (chieuDai + chieuRong);
	}

	@Override
	public double tinhDienTich() {
		return chieuDai * chieuRong;
	}
}
