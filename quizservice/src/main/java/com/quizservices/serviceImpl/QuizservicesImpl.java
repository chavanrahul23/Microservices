package com.quizservices.serviceImpl;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quizservices.QuizserviceApplication;
import com.quizservices.entity.Quiz;
import com.quizservices.repo.QuizRepository;
import com.quizservices.services.QuestionClient;
import com.quizservices.services.QuizService;

@Service
public class QuizservicesImpl implements QuizService {

	@Autowired
	private QuizRepository repo;
	
	@Autowired
	private QuestionClient questionClient;
	
	@Override
	public Quiz Add(Quiz quiz) {
		// TODO Auto-generated method stub
		return repo.save(quiz);
	}

	@Override
	public List<Quiz> get() {
		// TODO Auto-generated method stub
//		return repo.findAll();
		
		List<Quiz> quizzes = repo.findAll();
		
		List <Quiz> quizList = quizzes.stream().map(quiz -> {
			quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
			return quiz;
		}).collect(Collectors.toList());
		
		return quizList;
	}

	@Override
	public Quiz get(Long id) {
		// TODO Auto-generated method stub
//		return repo.findById(id).orElseThrow(() -> new RuntimeException("id not found"));
		Quiz quiz = repo.findById(id).orElseThrow(() -> new RuntimeException("id not found"));
		quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
		return quiz;
	}

}
