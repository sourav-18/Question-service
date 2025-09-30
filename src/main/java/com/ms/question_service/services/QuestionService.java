package com.ms.question_service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ms.question_service.Ai.GeminiAi;
import com.ms.question_service.dto.QuestionDto;
import com.ms.question_service.dto.TopicDto;
import com.ms.question_service.utils.JsonUtils;
import com.ms.question_service.utils.ResponseUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QuestionService {

    public Map<String, Object> generate(TopicDto topicDto) {
        String aiRes = GeminiAi.getQuestionByTopic(topicDto.getDetails());
        if(aiRes==null){
            return ResponseUtils.sendError("something wrong in ai", null);
        }
        List<QuestionDto> questions=null;
        try {
           questions = JsonUtils.parseJsonArray(aiRes, QuestionDto.class);
        } catch (Exception err) {
            return ResponseUtils.sendError("Failed to parse json", null);
        }
        return ResponseUtils.sendSuccess("Question fetch successfully", questions);

    }
}
