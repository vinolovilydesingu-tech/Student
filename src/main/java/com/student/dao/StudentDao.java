package com.student.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.entity.EmployeeEntity;
import com.student.entity.StudentEntity;
import com.student.repository.StudentRepository;

@Repository
public class StudentDao {
	@Autowired
	StudentRepository sr;
	public String postObj(List<StudentEntity> a)
	{
		sr.saveAll(a);
		return "Saved SuccessFully";
	}
	public String getValue(List<StudentEntity> b) {
		sr.findAll();
		return "Save sucessssss";
	}
	
	public String getDelete(List<StudentEntity> s, Integer c) {
		StudentEntity g=sr.findById(c).get();
		sr.delete(g);
		return "Delete SuccessFully";
		}
	

	public String getUpdate(List<StudentEntity> v,Integer s) {
	
	StudentEntity l=sr.findById(s).get();
	l.setName(v.getName());
	l.setSalary(v.getSalary());
	sr.save(l);
	return "Update Successfully";
	}
}
