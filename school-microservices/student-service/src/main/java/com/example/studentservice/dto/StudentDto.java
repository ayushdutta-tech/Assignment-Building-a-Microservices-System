
package com.example.studentservice.dto;

public class StudentDto {
    private Long id;
    private String name;
    private Integer age;
    private String course;

    public StudentDto() {}

    public StudentDto(Long id, String name, Integer age, String course) {
        this.id = id; this.name = name; this.age = age; this.course = course;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
