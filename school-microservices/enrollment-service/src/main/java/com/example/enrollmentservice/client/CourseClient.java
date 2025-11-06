
package com.example.enrollmentservice.client;

import com.example.enrollmentservice.dto.CourseDto;
import com.example.enrollmentservice.exception.CourseNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class CourseClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public CourseClient(RestTemplate restTemplate,
                        @Value("${services.course.base-url}") String baseUrl) {
        this.restTemplate = restTemplate; this.baseUrl = baseUrl;
    }

    public CourseDto getCourse(Long id) {
        try {
            ResponseEntity<CourseDto> response = restTemplate.getForEntity(baseUrl + "/courses/" + id, CourseDto.class);
            return response.getBody();
        } catch (HttpClientErrorException.NotFound ex) {
            throw new CourseNotFoundException();
        }
    }
}
