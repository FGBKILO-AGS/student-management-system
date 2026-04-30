package com.zby.demo.entity;

import lombok.Data;

@Data
public class StudentCourseInfo {
    private String studentId;
    private String studentName;
    private String courseId;
    private String courseName;
    private Double score1;
    private Double score2;
    private Double sumScore;
}
