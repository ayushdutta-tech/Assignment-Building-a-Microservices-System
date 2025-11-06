
package com.example.enrollmentservice.exception;

public class StudentNotFoundException extends ResourceNotFoundException {
    public StudentNotFoundException() { super("Student not found"); }
    public StudentNotFoundException(String message) { super(message); }
}
