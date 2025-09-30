package com.ms.question_service.repository;

import com.ms.question_service.entity.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepo extends JpaRepository<QuestionEntity,Integer> {

}
