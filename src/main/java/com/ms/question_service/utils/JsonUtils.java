package com.ms.question_service.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.ms.question_service.dto.QuestionDto;

import java.util.Collection;
import java.util.List;

public class JsonUtils {

    public static  <T> List<T> parseJsonArray (String JsonData, Class<T> clazz) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        TypeFactory typeFactory = objectMapper.getTypeFactory();
        List<T> listData = objectMapper.readValue(JsonData, typeFactory.constructCollectionType(List.class, clazz));
        return listData;
    }
}
