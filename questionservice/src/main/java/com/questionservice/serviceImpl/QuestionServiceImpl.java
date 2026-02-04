package com.questionservice.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.questionservice.entity.Question;
import com.questionservice.repository.QuestionRepository;
import com.questionservice.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService {

	@Autowired
	private QuestionRepository repo;
	
	@Override
	public Question add(Question question) {
		// TODO Auto-generated method stub
		return repo.save(question);
	}

	@Override
	public List<Question> get() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Question getOne(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow();
	}

	@Override
	public List<Question> listOfQuestions(Long id) {
		return repo.findByQuizId(id);
	}

}
