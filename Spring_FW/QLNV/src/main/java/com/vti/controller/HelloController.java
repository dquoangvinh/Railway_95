package com.vti.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Day 1 - Question 2. */
@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {

	@GetMapping
	public String getHello() {
		return "Hello World";
	}

	/** Bản chỉnh sửa: nhận vào 1 tên. Thiếu param name sẽ trả về lỗi 400. */
	@GetMapping("/greet")
	public String getHello(@RequestParam String name) {
		return "Hello " + name;
	}
}
