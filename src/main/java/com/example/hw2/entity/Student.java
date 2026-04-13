package com.example.hw2.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Student {
    private Long id;
    private String name;
    private String surname;
    private Integer exam;
    private String mark;

    public boolean isFailed() {
        return "F".equals(mark);
    }
}