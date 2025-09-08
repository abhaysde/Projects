package com.frontent.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.frontent.model.School;
import com.frontent.model.Student;

@Controller
@RequestMapping("/school")
public class SchoolController {

	@Autowired
	private RestTemplate restTemplate;
	private final String URL = "http://localhost:8081/school";

	@GetMapping(value = { "/", "/home" })
	public String viewAllSchools(Model model) {
		ResponseEntity<School[]> response = restTemplate.getForEntity(URL + "/all", School[].class);
		List<School> schools = Arrays.asList(response.getBody());
		model.addAttribute("schools", schools);
		return "/school/view-schools";
	}

	@GetMapping("/add-school")
	public String addSchool(Model model) {
		model.addAttribute("school", new School());
		model.addAttribute("actionname", "Add New School");
		return "/school/add-school";
	}

//	@PostMapping("/save")
//	public String saveSchool(@ModelAttribute School school) {
//		restTemplate.postForEntity(URL + "/add", school, String.class);
//		return "redirect:/school/home";
//	}

	@PostMapping("/save")
	public String saveOrUpdateSchool(@ModelAttribute School school) {

		restTemplate.postForEntity(URL + "/add", school, String.class);

		return "redirect:/school/home";

	}

	@GetMapping("/delete/{id}")
	public String deleteSchool(@PathVariable("id") int id) {
		restTemplate.delete(URL + "/" + id);
		return "redirect:/school/home";
	}

	@GetMapping("/update/{id}")
	public String updateSchool(@PathVariable("id") int id, Model model) {
		ResponseEntity<School> response = restTemplate.getForEntity(URL + "/" + id, School.class);
		School school = response.getBody();
		model.addAttribute("actionname", "Update School Details");
		model.addAttribute("school", school);
		return "/school/add-school";
	}

	@GetMapping("/students/{schoolId}")
	public String viewStudentsBySchool(@PathVariable int schoolId, Model model) {

		ResponseEntity<School> schoolResponse = restTemplate.getForEntity(URL + "/" + schoolId, School.class);
		model.addAttribute("school", schoolResponse.getBody());

		ResponseEntity<Student[]> response = restTemplate
				.getForEntity("http://localhost:8081/student/school/" + schoolId, Student[].class);
		model.addAttribute("students", Arrays.asList(response.getBody()));
		return "/school/students-by-school";
	}
}
