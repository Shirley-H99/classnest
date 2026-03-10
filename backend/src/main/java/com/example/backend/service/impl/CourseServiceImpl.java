package com.example.backend.service.impl;

import com.example.backend.entity.Course;
import com.example.backend.mapper.CourseMapper;
import com.example.backend.service.CourseService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    CourseMapper courseMapper;

    public List<Course> getByPage(int page, int pageSize, String name, LocalDate begin, LocalDate end) {
        PageHelper.startPage(page, pageSize);

        return courseMapper.getClass(name, begin, end);
    };

    public void deleteById(Integer id) {
        courseMapper.deleteById(id);
    }

    public void add(Course course) {
        course.setCreateTime(LocalDateTime.now());
        course.setUpdateTime(LocalDateTime.now());
        courseMapper.insert(course);
    }

    public Course getById(Integer id) {
        return courseMapper.getById(id);
    }

    public void update(Course course) {
        course.setUpdateTime(LocalDateTime.now());
        int updated = courseMapper.update(course);
        if (updated == 0) {
            throw new RuntimeException("Course not found");
        }
    }

    public List<Course> getAll() {
        return courseMapper.getAll();
    }
}
