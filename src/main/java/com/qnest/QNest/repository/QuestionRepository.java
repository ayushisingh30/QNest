package com.qnest.QNest.repository;

import com.qnest.QNest.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findBySubjectContainingIgnoreCase(String subject);

    List<Question> findByYear(Integer year);

    List<Question> findBySemester(Integer semester);

    List<Question> findByExamTypeIgnoreCase(String examType);
}