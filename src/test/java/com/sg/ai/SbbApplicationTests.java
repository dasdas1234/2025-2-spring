package com.sg.ai;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.sg.ai.question.Question;
import com.sg.ai.question.QuestionRepository;

@SpringBootTest
class SbbApplicationTests {
	
	@Autowired
	private QuestionRepository questionRepository;
	
	@Test
	void testJpa() {
		Question q1 = new Question();
		q1.setSubject("sbb가 뭔가요?");
		q1.setContent("sbb에 대해서 알고 싶습니다. 오늘은 11월 4일입니다");
		q1.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q1);

		Question q2 = new Question();
		q2.setSubject("기말시험 관련");
		q2.setContent("스프링 기말 평가는 어떻게 하나요, 시험도 보나요");
		q2.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q2);

		Question q3 = new Question();
		q3.setSubject("스프링 부트 버전");
		q3.setContent("현재 사용하는 스프링 부트 버전은 어디서 확인할 수 있나요?");
		q3.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q3);

		Question q4 = new Question();
		q4.setSubject("JPA 사용 이유");
		q4.setContent("스프링에서 JPA를 사용하는 이유가 뭔가요? JDBC와 차이가 궁금합니다.");
		q4.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q4);

		Question q5 = new Question();
		q5.setSubject("thymeleaf 문법 질문");
		q5.setContent("th:text와 th:utext의 차이가 뭔가요?");
		q5.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q5);

		Question q6 = new Question();
		q6.setSubject("Controller 역할");
		q6.setContent("Controller에서 요청을 처리하는 방식이 정확히 어떻게 되나요?");
		q6.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q6);

		Question q7 = new Question();
		q7.setSubject("Service 계층 필요성");
		q7.setContent("Controller와 Repository 사이에 Service 계층을 두는 이유가 궁금합니다.");
		q7.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q7);

		Question q8 = new Question();
		q8.setSubject("게시글 삭제 기능");
		q8.setContent("Question 엔티티에 삭제 기능을 추가하려면 어떻게 해야 하나요?");
		q8.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q8);

		Question q9 = new Question();
		q9.setSubject("에러 발생: Cannot resolve symbol 'questionRepository'");
		q9.setContent("questionRepository가 인식되지 않습니다. 어떤 부분을 확인해야 하나요?");
		q9.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q9);

		Question q10 = new Question();
		q10.setSubject("스프링 부트 실행 오류");
		q10.setContent("프로젝트 실행 시 포트 충돌 오류가 납니다. 해결 방법이 있을까요?");
		q10.setCreateDate(LocalDateTime.now());
		this.questionRepository.save(q10);

		
		
	}

}
