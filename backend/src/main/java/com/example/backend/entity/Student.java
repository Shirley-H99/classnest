package com.example.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Integer id; // ID
    private String name; // Name
    private String no; // Student number
    private Integer gender; // Gender, 1: Male, 2: Female
    private String phone; // Phone number
    private String idCard; // ID card number
    private Integer isCollege; // Whether from a college, 1: Yes, 0: No
    private String address; // Contact address
    private Integer degree; // Highest education level, 1: Junior high school, 2: High school, 3: Diploma, 4: Bachelor's degree, 5: Master's degree, 6: PhD
    private LocalDate graduationDate; // Graduation date
    private Integer classId; // Class ID
    private Short violationCount; // Number of violations
    private Short violationScore; // Deduction points for violations
    private LocalDateTime createTime; // Created time
    private LocalDateTime updateTime; // Updated time

    private String className; // Class name
}
