package com.example.backend.controller;

import com.example.backend.entity.Result;
import com.example.backend.entity.Staff;
import com.example.backend.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RequestMapping("/staff")
@RestController
public class StaffController {

    @Autowired
    private StaffService staffService;

    // @RequestParam(defaultValue = "1") can set default value for request parameters
    @GetMapping
    public Result getStaffByPage(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int pageSize,
                                 String name, Integer gender,
                                 @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                                 @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        return Result.success(staffService.getPage(page, pageSize, name, gender, begin, end));
    }

    @PostMapping
    public Result addStaff(@RequestBody Staff staff) {
        staffService.add(staff);
        return Result.success();
    }

    @DeleteMapping
    public Result deleteStaff(Integer[] ids) {
    // or "public Result delete(@RequestParam List<Integer> ids)" - need @RequestParam for list!
        staffService.deleteByIds(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Staff staff = staffService.getById(id);
        return Result.success(staff);
    }

    @PutMapping
    public Result updateStaff(@RequestBody Staff staff) {
        staffService.update(staff);
        return Result.success();
    }
}
