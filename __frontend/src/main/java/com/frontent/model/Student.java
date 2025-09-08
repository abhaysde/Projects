package com.frontent.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

	private int studentId;
	private String sName;
	private String email;
	private String phone;
	private int schoolId;
}
