package com.example.admin.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * QA Service Feign Client for Admin Service
 * 
 * Feign client interface for communicating with the QA Service.
 * Provides methods for admin moderation of questions and answers.
 * 
 * Endpoints:
 * - PUT /api/qa/questions/approve/{id} - Approve a question
 * - PUT /api/qa/answers/approve/{id} - Approve an answer
 * - DELETE /api/qa/questions/{id} - Delete a question
 * - DELETE /api/qa/answers/{id} - Delete an answer
 * 
 * @author DoConnect Team
 */
@FeignClient(name = "QA-SERVICE") // Service name registered with Eureka
public interface QAServiceClient {

    @PutMapping("/api/qa/questions/approve/{id}")
    Object approveQuestion(@PathVariable Long id);

    @PutMapping("/api/qa/answers/approve/{id}")
    Object approveAnswer(@PathVariable Long id);

    @DeleteMapping("/api/qa/questions/{id}")
    Object deleteQuestion(@PathVariable Long id);

    @DeleteMapping("/api/qa/answers/{id}")
    Object deleteAnswer(@PathVariable Long id);
}
