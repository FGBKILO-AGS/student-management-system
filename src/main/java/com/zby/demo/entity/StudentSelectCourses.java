package com.zby.demo.entity;

import lombok.Data;

import java.util.List;

@Data
public class StudentSelectCourses {

    private Student student;
    private List<StudentCourseInfo> studentSelectCourses;

}

