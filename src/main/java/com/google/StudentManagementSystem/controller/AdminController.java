package com.google.StudentManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.google.StudentManagementSystem.entity.Admin;
import com.google.StudentManagementSystem.service.AdminService;
@Controller
public class AdminController {
	 @Autowired
	    private AdminService adminService;

	    @PostMapping("/admin/login")
	    public String login(@ModelAttribute Admin admin) {

	        boolean result = adminService.login(admin);

	        if (result) {
	            return "redirect:/admin/home";
	        }

	        return "adminlogin";
	    }

}
