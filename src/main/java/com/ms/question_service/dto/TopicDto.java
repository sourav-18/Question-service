package com.ms.question_service.dto;


import com.ms.question_service.validation.TopicValidation;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class TopicDto {
    private long id ;

    @NotBlank(message = "details can not be empty" ,groups = {TopicValidation.OnCreate.class})
    @Size(min = 50, max = 5000, message = "Details must be between {min} and {max} characters", groups = {TopicValidation.OnCreate.class})
    private String details;

    @NotBlank(message = "subject can not be empty",groups = {TopicValidation.OnCreate.class})
    private String subject;
    private long crated_by;
}
