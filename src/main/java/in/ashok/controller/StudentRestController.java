package in.ashok.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ashok.entity.Student;
import in.ashok.repo.StudentRepository;

@RestController
public class StudentRestController {
	
	@Autowired
	private StudentRepository repo;
	
	@GetMapping("/students")
	public Iterable<Student> getAllStudents() {
		return repo.findAll();
	}
	
	@PostMapping("/student")
	public String addStudent(@RequestBody Student student) {
		repo.save(student);
		return "Student saved...";
	}
}
