package com.coforge.training.studentsoft.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.coforge.training.studentsoft.model.Student;

/**
*Author  :Samridhi.1.S
*Date    :Sep 30, 2025
*Time    :2:31:08 AM
*Project :student-management
*/

public class StudentRowMapper implements RowMapper<Student>{
	
	@Override
	public Student mapRow(ResultSet rs, int rowNum) throws SQLException{
	
	Student student=new Student();
	student.setRollNo(rs.getInt("rollNo")); //get values from table & set it to the Model properties
	student.setFirstName(rs.getString("firstName"));
	student.setLastName(rs.getString("lastName"));
	student.setGender(rs.getString("gender"));
	student.setCourse(rs.getString("course"));
	return student;

}
}
