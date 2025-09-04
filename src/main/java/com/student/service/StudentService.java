package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.dao.StudentDao;
import com.student.entity.StudentEntity;

@Service
public class StudentService {
	@Autowired
	StudentDao sd;
 public String postObj(List<StudentEntity> a) {
	 return sd.postObj(a);
 }
 
 public String getValue(List<StudentEntity> b)  {
	 return sd.getValue(b);
 }
 public String getDelete(List<StudentEntity> s,Integer c) {
	 return sd.getDelete(s,c);
 }

}
