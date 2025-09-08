package com.server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.server.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
