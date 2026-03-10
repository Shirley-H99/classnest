package com.example.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dept {
    // Important: DTO/entity must use Integer instead of int, String instead of str,
    // because String/Integer allows for null, and null always happen when matching external
    // data (frontend/database) to the current object
    private Integer id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
