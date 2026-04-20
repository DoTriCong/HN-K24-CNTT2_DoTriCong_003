package com.restaurant.hackathon.model.entity;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Course {
    private Long id;

    @NotBlank(message = "Ten khoa hoc khong duoc de trong")
    @Size(min = 5, max = 100, message = "Ten khoa hoc phai co do dai tu 5 den 100 ky tu")
    private String courseName;

    @NotBlank(message = "Giang vien khong duoc de trong")
    private String instructor;

    @NotNull(message = "Thoi luong khong duoc de trong")
    @Min(value = 1, message = "Thoi luong phai la so nguyen duong")
    @Max(value = 500, message = "Thoi luong khong duoc vuot qua 500 gio")
    private Integer duration;

    private String thumbnail;

    public Course() {
    }

    public Course(Long id, String courseName, String instructor, Integer duration, String thumbnail) {
        this.id = id;
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
        this.thumbnail = thumbnail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}
