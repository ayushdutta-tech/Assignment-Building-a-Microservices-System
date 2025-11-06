
package com.example.courseservice.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateCourseRequest {
    @NotBlank(message = "courseName is required")
    private String courseName;
    @NotBlank(message = "duration is required")
    private String duration;

    public CreateCourseRequest() {}

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
}
