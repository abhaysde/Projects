package com.frontent.controller;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import com.frontent.model.Student;

@Controller
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private RestTemplate restTemplate;

	private final String URL = "http://localhost:8081/student";

	@GetMapping(value = { "/", "/home" })
	public String home(Model model) {
		ResponseEntity<Student[]> response = restTemplate.getForEntity(URL + "/all", Student[].class);
		Student[] students = response.getBody();
		model.addAttribute("students", Arrays.asList(students));
		return "/student/student-list";
	}

	@GetMapping("/add-student")
	public String addStudent(Model model) {
		model.addAttribute("student", new Student());
		model.addAttribute("actionname", "Add New Student");
		return "/student/add-student";
	}

	@PostMapping("/take-student")
	public String takeStudent(@ModelAttribute Student student, Model model) {
		this.restTemplate.postForEntity(URL + "/add", student, String.class);
		model.addAttribute("student", new Student());
		return "redirect:/student/home";
	}

	@GetMapping("/update/{id}")
	public String updateStudent(@PathVariable("id") int id, Model model) {
		ResponseEntity<Student> forEntity = restTemplate.getForEntity(URL + "/" + id, Student.class);
		Student students = forEntity.getBody();
		model.addAttribute("student", students);
		model.addAttribute("actionname", "Update Student");
		return "/student/add-student";
	}

	
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") int id, Model model) {
		restTemplate.delete(URL + "/" + id);
		return "redirect:/student/home";
	}
}
