package com.google.StudentManagementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
@Data
@Entity
public class Admin {
	@Id
	private String email;

	private String password;

}
