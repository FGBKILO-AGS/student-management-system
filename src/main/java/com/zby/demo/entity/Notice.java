package com.zby.demo.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Notice {

  private int noticeId;
  private String noticeTitle;
  private String noticeContent;
  private Date noticeTime;

}