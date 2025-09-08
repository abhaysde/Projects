package com.server.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.server.model.School;
import com.server.repositories.SchoolRepo;

@Service
public class SchoolService {

	@Autowired
	private SchoolRepo schoolRepo;

	// CREATE
	public School addSchool(School student) {
		return schoolRepo.save(student);
	}

	// READ - Get all students
	public List<School> getAllSchools() {
		return schoolRepo.findAll();
	}

	// READ - Get a student by ID
	public Optional<School> getSchoolById(int id) {
		return schoolRepo.findById(id);
	}

	// UPDATE
	public School updateSchool(School updatedStudent) {
		return schoolRepo.save(updatedStudent);
	}

	// DELETE
	public void deleteSchool(int id) {
		schoolRepo.deleteById(id);
	}
}
