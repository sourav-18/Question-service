package com.ms.question_service.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.ms.question_service.Ai.GeminiAi;
import com.ms.question_service.dto.QuestionDto;
import com.ms.question_service.dto.TopicDto;
import com.ms.question_service.validation.TopicValidation;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicController {

    @PostMapping
    public QuestionDto create(@RequestBody TopicDto newTopic) throws JsonProcessingException {
//        GeminiAi.getAiRes(newTopic.getDetails());
//        System.out.println(newTopic.getDetails());
        String jsonData = """ 
                                ```json
                                [
                                {
                                        "question": "Which of the following is a primary function of algebra?",
                                "options": {
                            "one": "To visualize geometric shapes",
                                    "two": "To solve mathematical equations and derive unknown quantities",
                                    "three": "To interpret historical data",
                                    "four": "To compose musical melodies"
                        },
                        "answer": "two"
                  },
                        {
                            "question": "What do variables in algebra represent?",
                                "options": {
                            "one": "Known numerical values",
                                    "two": "Symbols representing unknown quantities",
                                    "three": "Geometric constants",
                                    "four": "Mathematical operations"
                        },
                            "answer": "two"
                        }
                ]
                ```
                """;

        String filterJson=jsonData.replace("```json","").replace("```","");
        ObjectMapper objectMapper = new ObjectMapper();
        TypeFactory typeFactory = objectMapper.getTypeFactory();
        List<QuestionDto> someClassList = objectMapper.readValue(filterJson, typeFactory.constructCollectionType(List.class, QuestionDto.class));
        return  someClassList.get(0);
//        return "";

    }


}
