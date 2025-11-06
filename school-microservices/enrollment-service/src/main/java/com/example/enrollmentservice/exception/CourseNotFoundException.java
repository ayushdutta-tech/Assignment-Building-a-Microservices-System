
package com.example.enrollmentservice.exception;

public class CourseNotFoundException extends ResourceNotFoundException {
    public CourseNotFoundException() { super("Course not found"); }
    public CourseNotFoundException(String message) { super(message); }
}
