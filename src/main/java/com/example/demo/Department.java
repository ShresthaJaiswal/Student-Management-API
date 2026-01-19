package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import scala.collection.immutable.List;

@Entity
public class Department {
    
    @Id
    @GeneratedValue
	private Long department_id;
    private String name;

    @OneToMany(mappedBy = "department")
    private List<Student> students;

    // Getters and Setters
    public Long getId() {
        return department_id;
    }

    public void setId(Long department_id) {
        this.department_id = department_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}