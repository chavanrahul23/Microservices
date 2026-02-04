package com.quizservices.services;

import java.util.List;

import com.quizservices.entity.Quiz;

public interface QuizService {

	Quiz Add (Quiz quiz);
	
	List<Quiz> get();
	
	Quiz get(Long id);
	
}
