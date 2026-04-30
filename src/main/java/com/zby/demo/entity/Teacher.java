package com.zby.demo.entity;

import lombok.Data;

@Data
public class Teacher {

  private String teacherId;
  private String password;
  private String teacherName;
  private String sex;
  private java.sql.Date workDate;
  private String telephone;
  private String email;
  private String address;
  private String teacherTitle;

}
