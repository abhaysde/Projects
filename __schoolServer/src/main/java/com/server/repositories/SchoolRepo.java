package com.server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.server.model.School;

@Repository
public interface SchoolRepo extends JpaRepository<School, Integer> {

}
