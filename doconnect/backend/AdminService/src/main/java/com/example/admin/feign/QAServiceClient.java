package com.example.admin.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "QA-SERVICE")
public interface QAServiceClient {

    // APPROVE QUESTION
    @PutMapping("/questions/approve/{id}")
    Object approveQuestion(@PathVariable Long id);

    // APPROVE ANSWER
    @PutMapping("/answers/approve/{id}")
    Object approveAnswer(@PathVariable Long id, @RequestBody Map<String, String> body);

    // DELETE QUESTION
    @DeleteMapping("/questions/{id}")
    Object deleteQuestion(@PathVariable Long id);

    // DELETE ANSWER
    @DeleteMapping("/answers/{id}")
    Object deleteAnswer(@PathVariable Long id);
}
