package com.example.qa.dto;

import lombok.Data;

/**
 * Answer Data Transfer Object
 * 
 * DTO for answer submission data.
 * Used to receive answer information from client requests.
 * 
 * Fields:
 * - questionId: ID of the question being answered
 * - answerText: The answer content
 * - answeredBy: Username of the user posting the answer
 * 
 * @author DoConnect Team
 */
@Data
public class AnswerDto {
    /** ID of the question this answer belongs to */
    private Long questionId;
    
    /** The answer content/text */
    private String answerText;
    
    /** Username of the user posting the answer */
    private String answeredBy;
}
