package com.quizservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quizservices.entity.Quiz;
import com.quizservices.services.QuizService;



@RequestMapping("/quiz")
@RestController
public class QuizController {

	@Autowired
	private QuizService quizService;
	
	@PostMapping
	public Quiz create(@RequestBody Quiz quiz) {
		return quizService.Add(quiz);
	}
	@GetMapping
	public List<Quiz> getAll() {
		return quizService.get();
	}
	
	@GetMapping("{id}")
	public Quiz getOne(@PathVariable Long id) {
		return quizService.get(id);
	}
	
	
}
