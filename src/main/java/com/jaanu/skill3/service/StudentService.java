package com.jaanu.skill3.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jaanu.skill3.entity.Student;
import com.jaanu.skill3.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student updateStudent(Long id, Student student) {
        Student s = repo.findById(id).orElse(null);
        if(s != null) {
            s.setName(student.getName());
            s.setEmail(student.getEmail());
            s.setAge(student.getAge());
            return repo.save(s);
        }
        return null;
    }

    public String deleteStudent(Long id) {
        repo.deleteById(id);
        return "Student Deleted Successfully";
    }
}