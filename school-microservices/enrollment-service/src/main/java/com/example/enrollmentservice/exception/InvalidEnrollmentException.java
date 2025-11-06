
package com.example.enrollmentservice.exception;

import com.example.enrollmentservice.exception.BadRequestException;

public class InvalidEnrollmentException extends BadRequestException {
    public InvalidEnrollmentException(String message) { super(message); }
}
