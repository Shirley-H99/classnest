package com.example.backend.service.impl;

import com.example.backend.entity.PageResult;
import com.example.backend.entity.Student;
import com.example.backend.mapper.StudentMapper;
import com.example.backend.service.StudentService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentMapper studentMapper;

    public PageResult<Student> getList(Integer page, Integer pageSize, String name, Integer degree, Integer classId){
        PageHelper.startPage(page,pageSize);
        Page<Student> result = (Page<Student>) studentMapper.get(name, degree, classId);


        return new PageResult(result.getTotal(),result.getResult());
    }

    public void deleteByIds(Integer[] ids){
        studentMapper.deleteByIds(ids);
    }

    public void add(Student student){
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.add(student);
    }

    public Student getById(Integer id){
        return studentMapper.getById(id);
    }


}
