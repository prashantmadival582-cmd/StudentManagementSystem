package com.google.StudentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.google.StudentManagementSystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	Student findByEmailAndPassword(String email, String password);
}
