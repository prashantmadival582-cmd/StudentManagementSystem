package com.google.StudentManagementSystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
	  @GetMapping("/")
	    public String home() {
	        return "index";
	    }

	    @GetMapping("/admin/login")
	    public String adminLogin() {
	        return "adminlogin";
	    }
	    @GetMapping("/admin/home")
	    public String adminHome() {
	        return "adminhome";
	    }
	    @GetMapping("/student/login")
	    public String studentLoginPage() {

	        return "studentlogin";

	    }
}
