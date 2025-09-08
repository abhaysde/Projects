package com.server.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.model.School;
import com.server.services.SchoolService;

@RestController
@RequestMapping("/school")
public class HandleSchool {

	@Autowired
	private SchoolService schoolService;

	// CREATE
	@PostMapping("/add")
	public ResponseEntity<School> addSchool(@RequestBody School school) {
		School createdSchool = schoolService.addSchool(school);
		return ResponseEntity.ok(createdSchool);
	}

	// READ
	@GetMapping("/all")
	public ResponseEntity<List<School>> getAllSchools() {
		List<School> schools = schoolService.getAllSchools();
		return ResponseEntity.ok(schools);
	}

	// READ
	@GetMapping("/{id}")
	public ResponseEntity<School> getSchoolById(@PathVariable("id") int id) {
		Optional<School> school = schoolService.getSchoolById(id);
		return school.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// UPDATE
	@PutMapping("/{id}")
	public ResponseEntity<School> updateSchool(@PathVariable("id") int id, @RequestBody School school) {
		try {
			school.setSchoolId(id); // Ensure the ID is set correctly
			School updatedSchool = schoolService.updateSchool(school);
			return ResponseEntity.ok(updatedSchool);
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

	// DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSchool(@PathVariable("id") int id) {
		schoolService.deleteSchool(id);
		return ResponseEntity.noContent().build();
	}
}
