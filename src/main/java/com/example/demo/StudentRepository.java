package com.example.demo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository: database operations (it's an interface)

// Interface: You just declare methods, Spring Data JPA auto-implements them. No code needed.

public interface StudentRepository extends JpaRepository<Student, Long> {

    Page<Student> findByAgeGreaterThanEqual(Integer age, Pageable pageable);
    Page<Student> findById(Long id, Pageable pageable);
}
