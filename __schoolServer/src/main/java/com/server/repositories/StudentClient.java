//package com.server.repositories;
//
//import java.util.List;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//import com.server.model.Student;
//
//@FeignClient(name = "student-service", url = "http://localhost:8082/student")
//public interface StudentClient {
//
//	@GetMapping("/school/{school-id}")
//	List<Student> findAllStudentsBySchool(@PathVariable("school-id") Integer schoolId);
//}
