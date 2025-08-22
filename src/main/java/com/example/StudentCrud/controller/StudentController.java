package com.example.StudentCrud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	@GetMapping("create")
	public String createStudent() {
		return "Student data base is created";
	}
	@GetMapping("fetch")
	public String fetchStudent() {
		return "Student data is fetching";
	}
}
