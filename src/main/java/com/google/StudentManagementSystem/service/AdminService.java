package com.google.StudentManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.StudentManagementSystem.entity.Admin;
import com.google.StudentManagementSystem.repository.AdminRepository;

@Service
public class AdminService {

	  @Autowired
	    private AdminRepository adminRepository;

	  public boolean login(Admin admin) {

		    Admin existingAdmin = adminRepository
		            .findByEmail(admin.getEmail())
		            .orElse(null);

		    return existingAdmin != null &&
		           existingAdmin.getPassword().equals(admin.getPassword());
		} 
}
