package com.google.StudentManagementSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.google.StudentManagementSystem.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, String>{
	 Optional<Admin> findByEmail(String email);
}
