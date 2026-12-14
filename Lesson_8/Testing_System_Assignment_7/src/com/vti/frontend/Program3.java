package com.vti.frontend;

import com.vti.backend.Exercise3;

public class Program3 {
	// Question 11: truyền link file muốn download vào args[0], ví dụ:
	// https://www.w3.org/TR/PNG/iso_8859-1.txt
	public static void main(String[] args) {
		new Exercise3().demo(args.length > 0 ? args[0] : null);
	}
}
