package com.example.user.service;

import com.app.entity.Task;
import com.app.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repo;

    public Task create(Task t) { return repo.save(t); }

    public List<Task> list() { return repo.findAll(); }

    public void delete(Long id) { repo.deleteById(id); }

    public Task update(Long id, Task t) {
        Task old = repo.findById(id).orElseThrow();
        old.setTitle(t.getTitle());
        old.setDescription(t.getDescription());
        old.setAssignedTo(t.getAssignedTo());
        old.setStatus(t.getStatus());
        return repo.save(old);
    }

    public Task updateStatus(Long id, String s) {
        Task t = repo.findById(id).orElseThrow();
        t.setStatus(s);
        return repo.save(t);
    }
}
