package com.qnest.QNest.service;

import com.qnest.QNest.dto.QuestionRequest;
import com.qnest.QNest.entity.Question;
import com.qnest.QNest.exception.ResourceNotFoundException;
import com.qnest.QNest.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // Create a new PYQ
    public Question createQuestion(QuestionRequest request) {

        Question question = new Question();

        question.setTitle(request.getTitle());
        question.setQuestionText(request.getQuestionText());
        question.setSubject(request.getSubject());
        question.setYear(request.getYear());
        question.setSemester(request.getSemester());
        question.setExamType(request.getExamType());

        return questionRepository.save(question);
    }

    // Get all PYQs
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // Get one PYQ by ID
    public Question getQuestionById(Long id) {

        return questionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Question not found with id: " + id
                        )
                );
    }

    // Update a PYQ
    public Question updateQuestion(Long id, QuestionRequest request) {

        Question question = getQuestionById(id);

        question.setTitle(request.getTitle());
        question.setQuestionText(request.getQuestionText());
        question.setSubject(request.getSubject());
        question.setYear(request.getYear());
        question.setSemester(request.getSemester());
        question.setExamType(request.getExamType());

        return questionRepository.save(question);
    }

    // Delete a PYQ
    public void deleteQuestion(Long id) {

        Question question = getQuestionById(id);

        questionRepository.delete(question);
    }

    // Search PYQs by subject
    public List<Question> searchBySubject(String subject) {
        return questionRepository
                .findBySubjectContainingIgnoreCase(subject);
    }

    // Filter PYQs by year
    public List<Question> filterByYear(Integer year) {
        return questionRepository.findByYear(year);
    }

    // Filter PYQs by semester
    public List<Question> filterBySemester(Integer semester) {
        return questionRepository.findBySemester(semester);
    }

    // Filter PYQs by exam type
    public List<Question> filterByExamType(String examType) {
        return questionRepository
                .findByExamTypeIgnoreCase(examType);
    }
}