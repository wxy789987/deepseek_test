package com.service;

import com.mapper.AnswerMapper;
import com.pojo.Answer;
import com.service.AnswerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnswerMapperImpl implements AnswerService {
    @Autowired
    AnswerMapper answerMapper;

    @Override
    public int insert(Answer answer) {
        return answerMapper.insert(answer);
    }
}
