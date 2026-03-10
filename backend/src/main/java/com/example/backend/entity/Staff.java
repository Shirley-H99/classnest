package com.example.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Staff {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private int gender;
    private String phone;
    private String role;
    private int job;
    private int salary;
    private String image;
    private LocalDate entryDate;
    private int deptId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String deptName;

    private List<Expr> exprList;
}
