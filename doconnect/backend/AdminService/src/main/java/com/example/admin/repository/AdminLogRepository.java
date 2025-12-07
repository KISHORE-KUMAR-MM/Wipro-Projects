package com.example.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.admin.entity.AdminLog;

/**
 * Admin Log Repository Interface
 * 
 * Spring Data JPA repository for AdminLog entity operations.
 * Extends JpaRepository to provide CRUD operations for admin action logs.
 * 
 * Used for storing and retrieving audit trail of admin actions.
 * 
 * @author DoConnect Team
 */
public interface AdminLogRepository extends JpaRepository<AdminLog, Long> { 
	
}
