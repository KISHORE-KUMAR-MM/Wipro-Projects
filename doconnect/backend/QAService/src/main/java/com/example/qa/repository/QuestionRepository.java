package com.example.qa.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.qa.entity.Question;

/**
 * Question Repository Interface
 * 
 * Spring Data JPA repository for Question entity operations.
 * Extends JpaRepository to provide CRUD operations and custom query methods.
 * 
 * Methods:
 * - findByStatus: Find questions by status (PENDING, APPROVED, REJECTED)
 * - findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase: Search questions
 * 
 * @author DoConnect Team
 */
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByStatus(String status);

    List<Question> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String title, String description
    );
}
