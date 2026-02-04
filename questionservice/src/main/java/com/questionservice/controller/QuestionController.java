package com.questionservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.questionservice.entity.Question;
import com.questionservice.service.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {

	@Autowired
	private QuestionService quesService;
	
	@PostMapping
	public Question create(@RequestBody Question question) {
		return quesService.add(question);
	}
	@GetMapping
	public List<Question> getAll() {
		return quesService.get();
	}
	
	@GetMapping("{id}")
	public Question getOne(@PathVariable Long id) {
		return quesService.getOne(id);
	}
	
	@GetMapping("/quiz/{id}")
	public List<Question> listOfQuestions(@PathVariable Long id) {
		return quesService.listOfQuestions(id);
	}
}
