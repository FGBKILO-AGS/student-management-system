package com.zby.demo.entity;

import lombok.Data;

@Data
public class CourseStudentInfo {
    private String studentId;
    private String studentName;
    private String studentClassId;
    private Double score1;
    private Double score2;
    private Double sumScore;
}
