package com.jaanu.skill3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jaanu.skill3.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}