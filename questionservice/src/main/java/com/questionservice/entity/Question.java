package com.questionservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
public class Question {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String question;

	private Long quizId;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public Question() {
		super();
	}

	public Question(Long id, String question) {
		super();
		this.id = id;
		this.question = question;
	}

	public Long getQuizId() {
		return quizId;
	}

	public void setQuizId(Long quizId) {
		this.quizId = quizId;
	}

	public Question(Long id, String question, Long quizId) {
		super();
		this.id = id;
		this.question = question;
		this.quizId = quizId;
	}

	@Override
	public String toString() {
		return "Question [id=" + id + ", question=" + question + ", quizId=" + quizId + ", getId()=" + getId()
				+ ", getQuestion()=" + getQuestion() + ", getQuizId()=" + getQuizId() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

	
}
