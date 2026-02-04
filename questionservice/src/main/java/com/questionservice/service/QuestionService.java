package com.questionservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.questionservice.entity.Question;


public interface QuestionService {

	Question add(Question question);
	
	List<Question> get();
	
	Question getOne(Long id);
	
	List<Question> listOfQuestions(Long id);
}
