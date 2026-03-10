package com.example.backend.service;

import com.example.backend.entity.PageResult;
import com.example.backend.entity.Staff;

import java.time.LocalDate;
import java.util.List;

public interface StaffService {

    PageResult<Staff> getPage(int page, int pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    void add(Staff staff);

    void deleteByIds(Integer[] ids);

    Staff getById(Integer id);

    void update(Staff staff);
}
