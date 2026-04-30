package com.zby.demo.entity;


import lombok.Data;

@Data
public class Student {

  private String studentId;
  private String password;
  private String studentName;
  private String studentClassId;
  private String sex;
  private java.sql.Date birthday;
  private String telephone;
  private String email;
  private String address;

}
