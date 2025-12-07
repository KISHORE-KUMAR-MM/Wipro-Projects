package com.example.qa.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.example.qa.entity.Question;
import com.example.qa.service.QuestionService;

/**
 * Question Controller
 * 
 * REST controller for question-related operations.
 * Provides endpoints for users to ask questions and admins to moderate them.
 * 
 * Endpoints:
 * - POST /api/questions/ask - Submit a new question (user)
 * - GET /api/questions/approved - Get all approved questions (user)
 * - GET /api/questions/pending - Get pending questions (admin)
 * - GET /api/questions/all - Get all questions (admin)
 * - PUT /api/questions/approve/{id} - Approve a question (admin)
 * - PUT /api/questions/reject/{id} - Reject a question (admin)
 * - PUT /api/questions/close/{id} - Close a question (admin)
 * - PUT /api/questions/resolve/{id} - Mark question as resolved (admin)
 * - GET /api/questions/{id} - Get question by ID
 * - GET /api/questions/search - Search questions by keyword
 * - DELETE /api/questions/{id} - Delete a question (admin)
 * - PUT /api/questions/update/{id} - Update a question (admin)
 * 
 * @author DoConnect Team
 */
@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    // ============================================================
    // USER → Ask question
    // ============================================================
    @PostMapping("/ask")
    public Question askQuestion(@RequestBody Question question) {
        return service.askQuestion(question);
    }

    // ============================================================
    // USER → View approved questions
    // ============================================================
    @GetMapping("/approved")
    public List<Question> getApprovedQuestions() {
        return service.getAllApprovedQuestions();
    }

    // ============================================================
    // ADMIN → View all pending questions
    // ============================================================
    @GetMapping("/pending")
    public List<Question> getPendingQuestions() {
        return service.getPendingQuestions();
    }

    // ============================================================
    // ADMIN → View all questions (pending + approved)
    // ============================================================
    @GetMapping("/all")
    public List<Question> getAllQuestions() {
        return service.getAllQuestions();
    }

    // ============================================================
    // ADMIN → Approve question
    // ============================================================
    @PutMapping("/approve/{id}")
    public Question approve(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        try {
            String approvedBy = body != null ? body.get("approvedBy") : null;
            if (approvedBy == null || approvedBy.trim().isEmpty()) {
                approvedBy = "Admin"; // Default value if not provided
            }
            return service.approveQuestion(id, approvedBy);
        } catch (Exception e) {
            System.err.println("Error approving question " + id + ": " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    // ============================================================
    // ADMIN → Reject question
    // ============================================================
    @PutMapping("/reject/{id}")
    public Question reject(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        try {
            String rejectedBy = body != null ? body.get("rejectedBy") : null;
            if (rejectedBy == null || rejectedBy.trim().isEmpty()) {
                rejectedBy = "Admin"; // Default value if not provided
            }
            return service.rejectQuestion(id, rejectedBy);
        } catch (Exception e) {
            System.err.println("Error rejecting question " + id + ": " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    // ============================================================
    // ADMIN → Close question thread
    // ============================================================
    @PutMapping("/close/{id}")
    public Question close(@PathVariable Long id) {
        return service.closeQuestion(id);
    }

    // ============================================================
    // ADMIN → Mark question as resolved
    // ============================================================
    @PutMapping("/resolve/{id}")
    public Question resolve(@PathVariable Long id) {
        return service.resolveQuestion(id);
    }

    // ============================================================
    // USER / ADMIN → Get question by ID
    // ============================================================
    @GetMapping("/{id}")
    public Question getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ============================================================
    // USER / ADMIN → Search questions
    // ============================================================
    @GetMapping("/search")
    public List<Question> search(@RequestParam String keyword) {
        return service.search(keyword);
    }

    // ============================================================
    // ADMIN → Delete question
    // ============================================================
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteQuestion(id);
        return "Question deleted successfully";
    }

    // ============================================================
    // ADMIN → Update question (topic/title/description)
    // ============================================================
    @PutMapping("/update/{id}")
    public Question update(
            @PathVariable Long id,
            @RequestBody Question updated
    ) {
        return service.updateQuestion(id, updated);
    }
}
