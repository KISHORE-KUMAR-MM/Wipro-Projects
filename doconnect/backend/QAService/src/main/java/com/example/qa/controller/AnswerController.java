package com.example.qa.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.example.qa.entity.Answer;
import com.example.qa.service.AnswerService;

/**
 * Answer Controller
 * 
 * REST controller for answer-related operations.
 * Provides endpoints for users to post answers and admins to moderate them.
 * 
 * Endpoints:
 * - POST /api/answers/post - Post a new answer (user, saved as PENDING)
 * - GET /api/answers/question/{questionId} - Get approved answers for a question (user)
 * - GET /api/answers/pending - Get all pending answers (admin)
 * - PUT /api/answers/approve/{id} - Approve an answer (admin)
 * - PUT /api/answers/reject/{id} - Reject an answer (admin)
 * 
 * Workflow:
 * 1. User posts answer → Status: PENDING
 * 2. Admin reviews and approves/rejects → Status: APPROVED/REJECTED
 * 3. Approved answers are visible to users
 * 
 * @author DoConnect Team
 */
@RestController
@RequestMapping("/api/answers")
public class AnswerController {

    private final AnswerService service;

    public AnswerController(AnswerService service) {
        this.service = service;
    }

    // ============================================================
    // USER → POST ANSWER (automatically saved as PENDING)
    // ============================================================
    @PostMapping("/post")
    public Answer postAnswer(@RequestBody Answer answer) {
        return service.postAnswer(answer);
    }

    // ============================================================
    // USER → Get APPROVED answers for a question
    // ============================================================
    @GetMapping("/question/{questionId}")
    public List<Answer> getApprovedAnswers(@PathVariable Long questionId) {
        return service.getApprovedAnswers(questionId);
    }

    // ============================================================
    // ADMIN → Get all PENDING answers for moderation
    // ============================================================
    @GetMapping("/pending")
    public List<Answer> getPendingAnswers() {
        return service.getPendingAnswers();
    }

    // ============================================================
    // ADMIN → Approve answer
    // ============================================================
    @PutMapping("/approve/{id}")
    public Answer approve(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String approvedBy = body != null ? body.get("approvedBy") : null;
            if (approvedBy == null || approvedBy.trim().isEmpty()) {
                approvedBy = "Admin"; // Default value if not provided
            }
            return service.approveAnswer(id, approvedBy);
        } catch (Exception e) {
            System.err.println("Error approving answer " + id + ": " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    // ============================================================
    // ADMIN → Reject answer
    // ============================================================
    @PutMapping("/reject/{id}")
    public Answer reject(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String rejectedBy = body != null ? body.get("rejectedBy") : null;
            if (rejectedBy == null || rejectedBy.trim().isEmpty()) {
                rejectedBy = "Admin"; // Default value if not provided
            }
            return service.rejectAnswer(id, rejectedBy);
        } catch (Exception e) {
            System.err.println("Error rejecting answer " + id + ": " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
