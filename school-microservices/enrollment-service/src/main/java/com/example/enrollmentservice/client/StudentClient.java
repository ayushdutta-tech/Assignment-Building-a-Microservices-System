
package com.example.enrollmentservice.client;

import com.example.enrollmentservice.dto.StudentDto;
import com.example.enrollmentservice.exception.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class StudentClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public StudentClient(RestTemplate restTemplate,
                         @Value("${services.student.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public StudentDto getStudent(Long id) {
        try {
            ResponseEntity<StudentDto> response = restTemplate.getForEntity(baseUrl + "/students/" + id, StudentDto.class);
            return response.getBody();
        } catch (HttpClientErrorException.NotFound ex) {
            throw new StudentNotFoundException();
        }
    }
}
