package com.controller;

import com.pojo.Answer;
import com.pojo.Question;
import com.pojo.User;
import com.service.AnswerService;
import com.service.DeepSeekClientService;
import com.service.DeepSeekClientServiceImpl;
import com.service.QuestionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;

@Controller
public class AiController {
    @Autowired
    private DeepSeekClientService deepSeekClientService;
    @Autowired
    private QuestionService questionService;
    @Autowired
    private AnswerService answerService;

    @PostMapping("chat")
    public String chat(@RequestParam("content") String questionContent,
                       Model model,
                       HttpServletRequest request) {
        try {
            // 获取当前登录用户
            User user = (User) request.getSession().getAttribute("user");
            if (user == null) {
                model.addAttribute("error", "请先登录");
                return "views/index"; // 返回登录页面
            }
            model.addAttribute("user", user);
            // 保存用户问题到数据库
            Question question = new Question();
            question.setUserId(user.getId());
            question.setContent(questionContent);
            question.setCreateTime(new Date());
            questionService.insert(question);

            // 调用DeepSeek模型API获取回答
            String answerContent = deepSeekClientService.getAnswer(questionContent);

            // 保存AI回答到数据库
            Answer answer = new Answer();
            answer.setQuestionId(question.getId());
            answer.setContent(answerContent);
            answer.setCreateTime(new Date());
            answerService.insert(answer);

            // 将回答传递给前端页面
            model.addAttribute("response", answerContent);
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "处理问题时出错: " + e.getMessage());
        }
        return "views/Talk"; // 返回聊天页面
    }
}