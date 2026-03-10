package com.example.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    private Integer id; // ID
    private String name; // Class name
    private String room; // Classroom
    private LocalDate beginDate; // Start date
    private LocalDate endDate; // End date
    private Integer masterId; // Homeroom teacher ID
    private Integer subject; // Subject
    private LocalDateTime createTime; // Created time
    private LocalDateTime updateTime; // Updated time

//    private String masterName; // Homeroom teacher name
//    private String status; // Class status - Not started, In progress, Completed
}
