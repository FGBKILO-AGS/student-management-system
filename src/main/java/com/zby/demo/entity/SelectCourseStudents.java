package com.zby.demo.entity;


import lombok.Data;

import java.util.List;

@Data
public class SelectCourseStudents {
    private Course course;
    private List<CourseStudentInfo> selectCourseStudents;
}
