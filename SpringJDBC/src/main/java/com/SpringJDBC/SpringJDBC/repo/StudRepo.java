package com.SpringJDBC.SpringJDBC.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
//import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.SpringJDBC.SpringJDBC.model.Student;

@Repository
public class StudRepo {
	private JdbcTemplate template;
	
	public JdbcTemplate getTemplate() {
		return template;
	}
	@Autowired
	public void setTemplate(JdbcTemplate template) {
		this.template = template;
	}
	
	
	public void save(Student stud) {
		String sql="insert into student(id, name, tech) values(?,?,?)";
		template.update(sql,stud.getId(),stud.getName(),stud.getTech());
		
		
	}
	public List<Student> findAll(){
		
		String sql ="select * from Student";
		
		RowMapper<Student> mapper=new RowMapper<Student>() {
			@Override
			public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
				
				Student s=new Student();
				s.setId(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setTech(rs.getString(3));
				
				return s;
			}};
		List<Student> ss=template.query(sql,mapper);
		
		return ss;
	}

}
