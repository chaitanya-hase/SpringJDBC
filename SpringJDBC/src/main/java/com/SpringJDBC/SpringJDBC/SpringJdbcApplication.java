package com.SpringJDBC.SpringJDBC;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.SpringJDBC.SpringJDBC.model.Student;
import com.SpringJDBC.SpringJDBC.repo.StudRepo;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcApplication.class, args);
		
		Student stud=context.getBean(Student.class);
		stud.setId(110);
		stud.setName("chaitanya");
		stud.setTech("java");
		
		StudRepo repo=context.getBean(StudRepo.class);
		repo.save(stud);
		
		System.out.println(repo.findAll());
		
	}

}
 