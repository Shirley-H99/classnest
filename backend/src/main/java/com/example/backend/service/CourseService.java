package com.example.backend.service;

import com.example.backend.entity.Course;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public interface CourseService {

    List<Course> getByPage(int page, int pageSize, String name, LocalDate begin, LocalDate end);

    void deleteById(Integer id);

    void add(Course course);

    Course getById(Integer id);

    void update(Course course);

    List<Course> getAll();
}
