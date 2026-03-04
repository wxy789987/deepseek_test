package com.service;

import com.mapper.QuestionMapper;
import com.pojo.Question;
import com.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuestionServiceImpl implements QuestionService {
    @Autowired
    QuestionMapper questionMapper;
    @Override
    public int insert(Question question) {
        return questionMapper.insert(question);
    }
}
