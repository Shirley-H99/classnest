package com.example.backend.controller;

import com.example.backend.entity.Course;
import com.example.backend.entity.Result;
import com.example.backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/class")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public Result getByPage(int page, int pageSize, String name, @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate begin, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        //courseService.getByPage(page, pageSize, name, begin, end);
        return Result.success(courseService.getByPage(page, pageSize, name, begin, end));
    }

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        courseService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Course course) {
        courseService.add(course);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        return Result.success(courseService.getById(id));
    }

    @PutMapping
    public Result update(@RequestBody Course course) {
        courseService.update(course);
        return Result.success();
    }

    @GetMapping("/list")
    public Result getAll() {
        return Result.success(courseService.getAll());
    }

}
