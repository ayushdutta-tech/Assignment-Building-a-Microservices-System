
package com.example.studentservice.service;

import com.example.studentservice.dto.CreateStudentRequest;
import com.example.studentservice.dto.StudentDto;
import com.example.studentservice.exception.ResourceNotFoundException;
import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentDto create(CreateStudentRequest req) {
        Student s = new Student(req.getName(), req.getAge(), req.getCourse());
        s = repository.save(s);
        return toDto(s);
    }

    public StudentDto getById(Long id) {
        Student s = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return toDto(s);
    }

    public List<StudentDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    private StudentDto toDto(Student s) {
        return new StudentDto(s.getId(), s.getName(), s.getAge(), s.getCourse());
    }
}
