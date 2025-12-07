package com.example.qa.dto;

import lombok.Data;

/**
 * Question Data Transfer Object
 * 
 * DTO for question submission data.
 * Used to receive question information from client requests.
 * 
 * Fields:
 * - topic: Question category/topic
 * - title: Question title
 * - description: Detailed question description
 * - postedBy: Username of the user posting the question
 * 
 * @author DoConnect Team
 */
@Data
public class QuestionDto {
    /** Question category/topic */
    private String topic;
    
    /** Question title */
    private String title;
    
    /** Detailed question description */
    private String description;
    
    /** Username of the user posting the question */
    private String postedBy;
}
