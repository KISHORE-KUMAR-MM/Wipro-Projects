package com.example.qa.dto;

import lombok.Data;

/**
 * Update Status Data Transfer Object
 * 
 * DTO for updating the status of questions or answers.
 * Used in admin moderation operations.
 * 
 * Fields:
 * - status: New status value (e.g., APPROVED, REJECTED, PENDING)
 * 
 * @author DoConnect Team
 */
@Data
public class UpdateStatusDto {
    /** New status value for the question or answer */
    private String status;
}
