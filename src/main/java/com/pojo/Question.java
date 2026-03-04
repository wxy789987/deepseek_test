package com.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Question {
    private int id;
    private int userId;
    private String content;
    private String sessionId;
    private Date createTime;
}
