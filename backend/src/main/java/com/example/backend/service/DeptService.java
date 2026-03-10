package com.example.backend.service;

import com.example.backend.entity.Dept;

import java.util.List;

public interface DeptService {
    public List<Dept> findAll();
    public void deleteById(Integer id);
    public void addDept(Dept dept);
    public Dept findById(Integer id);
    public void update(Dept dept);
}
