package com.ms.question_service.entity;

import com.ms.question_service.utils.DbEmbeddableUtils;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Type;

import java.util.Map;

@Entity(name = "questions")
@Data
public class QuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    private String question;

    @Column(columnDefinition = "json")
    private DbEmbeddableUtils options;
    private String answer;
    private Integer TopicId;
}
