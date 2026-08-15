package com.qnest.QNest.controller;

import com.qnest.QNest.dto.QuestionRequest;
import com.qnest.QNest.entity.Question;
import com.qnest.QNest.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // ADMIN can create a new PYQ
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> createQuestion(
            @Valid @RequestBody QuestionRequest request) {

        Question question = questionService.createQuestion(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(question);
    }

    // STUDENT and ADMIN can view all PYQs
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {

        return ResponseEntity.ok(
                questionService.getAllQuestions()
        );
    }

    // STUDENT and ADMIN can view one PYQ
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                questionService.getQuestionById(id)
        );
    }

    // ADMIN can update a PYQ
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody QuestionRequest request) {

        return ResponseEntity.ok(
                questionService.updateQuestion(id, request)
        );
    }

    // ADMIN can delete a PYQ
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteQuestion(
            @PathVariable Long id) {

        questionService.deleteQuestion(id);

        return ResponseEntity.noContent().build();
    }

    // STUDENT and ADMIN can search PYQs by subject
    @GetMapping("/search")
    public ResponseEntity<List<Question>> searchBySubject(
            @RequestParam String subject) {

        return ResponseEntity.ok(
                questionService.searchBySubject(subject)
        );
    }

    // STUDENT and ADMIN can filter PYQs by year
    @GetMapping("/filter/year")
    public ResponseEntity<List<Question>> filterByYear(
            @RequestParam Integer year) {

        return ResponseEntity.ok(
                questionService.filterByYear(year)
        );
    }

    // STUDENT and ADMIN can filter PYQs by semester
    @GetMapping("/filter/semester")
    public ResponseEntity<List<Question>> filterBySemester(
            @RequestParam Integer semester) {

        return ResponseEntity.ok(
                questionService.filterBySemester(semester)
        );
    }

    // STUDENT and ADMIN can filter PYQs by exam type
    @GetMapping("/filter/exam-type")
    public ResponseEntity<List<Question>> filterByExamType(
            @RequestParam String examType) {

        return ResponseEntity.ok(
                questionService.filterByExamType(examType)
        );
    }
}