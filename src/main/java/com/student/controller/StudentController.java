package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.entity.StudentEntity;
import com.student.service.StudentService;

//import org.springframework.stereotype.Service;

@RestController
@RequestMapping(value="/stu/api")

public class StudentController {
	
@Autowired
StudentService ss;
@PostMapping(value="/postvalue")
public String postObj (@RequestBody List<StudentEntity> a) {
	return ss.postObj(a);
}
@GetMapping(value="/getAll")
public String getValue(@RequestBody List<StudentEntity> b) {
	return ss.getValue(b);
}
	
@DeleteMapping(value="/Id/{c}")
public String getDelete(@RequestBody List<StudentEntity> s,@PathVariable Integer c) {
	return ss.getDelete(s,c);
}

@PutMapping(value="/update/{v}")
public String getUpdate(@RequestBody List<StudentEntity> v,@PathVariable Integer s) {
	return ss.getUpdate(v,s);
}
	
	
	

}
