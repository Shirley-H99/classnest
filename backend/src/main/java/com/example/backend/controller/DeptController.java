package com.example.backend.controller;

import com.example.backend.entity.Dept;
import com.example.backend.entity.Result;
import com.example.backend.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result getDepts(){
        List<Dept> depts = deptService.findAll();
        return Result.success(depts);
    }

    // case: "/depts?id=3" (data in request param)
    @DeleteMapping
    public Result deleteDept(Integer id){
        deptService.deleteById(id);
        return Result.success();
    }

    // case: data in request body json file. The attributes name in json should exactly match
    // attributes in Dept
    @PostMapping
    public Result newDept(@RequestBody Dept dept){
        deptService.addDept(dept);
        return Result.success();
    }

    // 查询回显
    // case: data in request path. If the attribute name does not exactly match the input of
    // the method, we have to do "@PathVariable("id") Integer deptId"
    // two+ attributes:
    // @GetMapping("/{id}/{sta}")
    // public Result getDeptById(@PathVariable Integer id, @PathVariable Integer sta){}
    @GetMapping("/{id}")
    public Result getDeptById(@PathVariable Integer id){
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        deptService.update(dept);
        return Result.success();
    }


}
