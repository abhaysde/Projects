package com.server.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.server.model.Student;
import com.server.repositories.StudentRepo;

@Service
public class StudentService {

	@Autowired
	private StudentRepo studentRepo;

	// CREATE
	public Student addStudent(Student student) {
		return studentRepo.save(student);
	}

	// READ - Get all students
	public List<Student> getAllStudents() {
		return studentRepo.findAll();
	}

	// READ - Get a student by ID
	public Optional<Student> getStudentById(int id) {
		return studentRepo.findById(id);
	}

	// UPDATE
	public Student updateStudent(int id, Student updatedStudent) {
		updatedStudent.setStudentId(id);
		return studentRepo.save(updatedStudent);
	}

	// DELETE
	public void deleteStudent(int id) {
		studentRepo.deleteById(id);
	}
}
