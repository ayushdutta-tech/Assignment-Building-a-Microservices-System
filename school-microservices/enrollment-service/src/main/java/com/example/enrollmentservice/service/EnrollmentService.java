
package com.example.enrollmentservice.service;

import com.example.enrollmentservice.client.CourseClient;
import com.example.enrollmentservice.client.StudentClient;
import com.example.enrollmentservice.dto.CourseDto;
import com.example.enrollmentservice.dto.EnrollmentDto;
import com.example.enrollmentservice.dto.EnrollmentResponseDto;
import com.example.enrollmentservice.dto.StudentDto;
import com.example.enrollmentservice.exception.InvalidEnrollmentException;
import com.example.enrollmentservice.exception.ResourceNotFoundException;
import com.example.enrollmentservice.model.Enrollment;
import com.example.enrollmentservice.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repository;
    private final StudentClient studentClient;
    private final CourseClient courseClient;

    public EnrollmentService(EnrollmentRepository repository, StudentClient studentClient, CourseClient courseClient) {
        this.repository = repository;
        this.studentClient = studentClient;
        this.courseClient = courseClient;
    }

    public EnrollmentDto enroll(Long studentId, Long courseId) {
        // Validate student & course from remote services
        StudentDto student = studentClient.getStudent(studentId);
        CourseDto course = courseClient.getCourse(courseId);

        if (repository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new InvalidEnrollmentException("Student already enrolled to this course");
        }

        Enrollment saved = repository.save(new Enrollment(studentId, courseId));
        return new EnrollmentDto(saved.getId(), saved.getStudentId(), saved.getCourseId(), saved.getEnrolledAt());
    }

    public EnrollmentResponseDto getEnrollments(Long studentId) {
        StudentDto student = studentClient.getStudent(studentId); // throws 404 if not found
        List<Enrollment> enrollments = repository.findByStudentId(studentId);
        List<String> courseNames = enrollments.stream()
                .map(e -> courseClient.getCourse(e.getCourseId()))
                .map(CourseDto::getCourseName)
                .collect(Collectors.toList());
        return new EnrollmentResponseDto(student.getName(), courseNames);
    }
}
