
package com.example.courseservice.service;

import com.example.courseservice.dto.CourseDto;
import com.example.courseservice.dto.CreateCourseRequest;
import com.example.courseservice.exception.ResourceNotFoundException;
import com.example.courseservice.model.Course;
import com.example.courseservice.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) { this.repository = repository; }

    public CourseDto create(CreateCourseRequest req) {
        Course c = new Course(req.getCourseName(), req.getDuration());
        c = repository.save(c);
        return toDto(c);
    }

    public CourseDto getById(Long id) {
        Course c = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return toDto(c);
    }

    public List<CourseDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    private CourseDto toDto(Course c) {
        return new CourseDto(c.getId(), c.getCourseName(), c.getDuration());
    }
}
