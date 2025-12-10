package com.example.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.user.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {}
