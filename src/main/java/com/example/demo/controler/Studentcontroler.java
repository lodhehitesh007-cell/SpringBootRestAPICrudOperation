package com.example.demo.controler;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.registry.ImportHttpServices.Container;

import com.example.demo.Repository.StudentRepository;
import com.example.demo.entity.Student;
import com.example.demo.exception.IDNotfoundexception;
import com.example.demo.fieldmissing.MandatoryfieldmissingException;

@RestController
public class Studentcontroler {
	
	@Autowired
	private StudentRepository repos;
	
	
	@GetMapping("/students")
	public List<Student> getAllStudents() {
		return repos.findAll();		
	}
	
	@GetMapping("/student/{id}")
	public Student getStudent(@PathVariable int id) {
		Optional<Student>std = repos.findById(id);
		if(std.isPresent()) {
			return std.get();
		}
		else {
			throw new IDNotfoundexception("student is not present in the system");
		}
	}
	
	@PostMapping("/student/add")
	public ResponseEntity<Student> createStudent(@RequestBody Student st) {
		
		if(st.getName().isEmpty())
		{
			throw new MandatoryfieldmissingException("mandatory field name is missing ");
		}
		Student std = repos.save(st);
		return ResponseEntity.status(HttpStatus.CREATED).body(std);
	}
	
	@PutMapping("/student/update/{id}")
	public Student updateStudents(@PathVariable int id, @RequestBody Student stud) {
		Student st  =repos.findById(id).get();
		st.setName(stud.getName());
		st.setPercentage(stud.getPercentage());
		st.setBranch(stud.getBranch());
		repos.save(st);
		return st;
	}
	
	@DeleteMapping("/student/delete/{id}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void removeStudent(@PathVariable int id ) {
		Student st = repos.findById(id).get();
		repos.delete(st);

	}
	 
}
