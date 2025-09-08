package com.frontent.model;

import java.util.List;

import lombok.Data;

@Data
public class Response {

	private String sName;
	private String email;
	private List<Student> students;

}
