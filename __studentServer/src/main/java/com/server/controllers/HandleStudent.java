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

import com.server.model.Student;
import com.server.services.StudentService;

@RestController
@RequestMapping("/student")
public class HandleStudent {

	@Autowired
	private StudentService studentService;

	@GetMapping
	public String hello() {
		return "Working fine";
	}

	// CREATE - Add a new student
	@PostMapping("/add")
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
		Student createdStudent = studentService.addStudent(student);
		return ResponseEntity.ok(createdStudent);
	}

	// READ - Get all students
	@GetMapping("/all")
	public ResponseEntity<List<Student>> getAllStudents() {
		List<Student> students = studentService.getAllStudents();
		return ResponseEntity.ok(students);
	}

	// READ - Get a student by ID
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable("id") int id) {
		Optional<Student> student = studentService.getStudentById(id);
		return student.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// UPDATE - Update a student by ID
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable("id") int id, @RequestBody Student student) {
		try {
			Student updatedStudent = studentService.updateStudent(id, student);
			return ResponseEntity.ok(updatedStudent);
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

	// DELETE - Delete a student by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable("id") int id) {
		studentService.deleteStudent(id);
		return ResponseEntity.noContent().build();
	}
}
