package com.zby.demo.entity;

import lombok.Data;

import java.sql.Date;

@Data
public class Course {

    private String courseId;
    private String courseType;
    private String courseName;
    private String info;
    private long credits;
    private long time;
    private Date beginDate;
    private Date endDate;
    private String teacherId;
    private String status;
    private Double score1;
    private Double score2;

}
