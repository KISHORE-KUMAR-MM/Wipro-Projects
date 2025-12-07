package com.example.qa.service;

import java.util.List;
import com.example.qa.entity.Answer;

/**
 * Answer Service Interface
 * 
 * Service interface for answer-related business logic.
 * Defines operations for answer posting, retrieval, and moderation.
 * 
 * Operations:
 * - User operations: post answer, view approved answers
 * - Admin operations: approve, reject pending answers
 * 
 * @author DoConnect Team
 */
public interface AnswerService {

    Answer postAnswer(Answer answer);

    List<Answer> getApprovedAnswers(Long questionId);

    List<Answer> getPendingAnswers();

    Answer getById(Long id);

    List<Answer> getAllAnswersForQuestion(Long questionId);

    List<Answer> getAnswersByUser(String username);

    // ADMIN ACTIONS
    Answer approveAnswer(Long id, String approvedBy);

    Answer rejectAnswer(Long id, String rejectedBy);
}