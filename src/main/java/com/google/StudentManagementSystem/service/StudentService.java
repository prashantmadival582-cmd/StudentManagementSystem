package com.google.StudentManagementSystem.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.StudentManagementSystem.entity.Student;
import com.google.StudentManagementSystem.repository.StudentRepository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class StudentService {
	 @Autowired
	    private StudentRepository   studentRepository;

	 public void saveStudent(Student student) {

		    student.setPaymentStatus("PENDING");

		    studentRepository.save(student);

		}

	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }
	    public void deleteStudent(Long id) {
	        studentRepository.deleteById(id);
	    }
	    
	    public Student getStudentById(Long id) {

	        return studentRepository.findById(id).orElse(null);

	    }
	    public void updateStudent(Student student) {

	        studentRepository.save(student);

	    }
	    //for student login
	    public Student login(String email, String password) {

	        return studentRepository.findByEmailAndPassword(email, password);

	    }
	    
	    
	    //pagination
	    public Page<Student> getStudentsByPage(int pageNo, int pageSize) {

	        Pageable pageable = PageRequest.of(pageNo, pageSize);

	        return studentRepository.findAll(pageable);
	    }

}
