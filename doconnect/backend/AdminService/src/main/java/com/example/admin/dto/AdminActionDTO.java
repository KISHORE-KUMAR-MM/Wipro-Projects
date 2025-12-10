package com.example.admin.dto;

import lombok.*;

/**
 * Admin Action Data Transfer Object
 * 
 * DTO for recording admin actions for audit logging.
 * Used to transfer admin action information to the logging service.
 * 
 * Fields:
 * - adminUsername: Username of the admin performing the action
 * - action: Type of action (e.g., APPROVE_QUESTION, DELETE_ANSWER, DEACTIVATE_USER)
 * - targetType: Type of resource being acted upon (QUESTION, ANSWER, USER)
 * - targetId: ID of the resource being acted upon
 * 
 * @author DoConnect Team
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminActionDTO {
    /** Username of the admin performing the action */
    private String adminUsername;
    
    /** Type of action performed */
    private String action;
    
    /** Type of resource being acted upon */
    private String targetType;
    
    /** ID of the resource being acted upon */
    private Long targetId;
    
    /** Description of resource being acted upon */
    private String description;
}
