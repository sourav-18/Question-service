package com.ms.question_service.controllers;

import com.ms.question_service.dto.QuestionDto;
import com.ms.question_service.dto.TopicDto;
import com.ms.question_service.services.QuestionService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ms.question_service.validation.TopicValidation;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/generate")
    public Map<String, Object> generate(@Validated(TopicValidation.class) @RequestBody TopicDto topicDto) {
        return questionService.generate(topicDto);
    }
}
