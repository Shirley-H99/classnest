package com.example.backend.service;

import com.example.backend.entity.PageResult;
import com.example.backend.entity.Student;

import java.util.List;

public interface StudentService {
    PageResult<Student> getList(Integer page, Integer pageSize, String name, Integer degree, Integer classId);

    void deleteByIds(Integer[] ids);

    void add(Student student);

    Student getById(Integer id);
}
