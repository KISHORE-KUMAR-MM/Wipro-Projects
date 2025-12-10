package com.example.user.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.user.entity.Task;
import com.example.user.service.TaskService;

@RestController
@RequiredArgsConstructor
public class DashboardController {

    private final TaskService taskService;

    // TEAM LEAD FULL CRUD
    @PostMapping("/tl/task")
    public Task create(@RequestBody Task t){ return taskService.create(t); }

    @PutMapping("/tl/task/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task t){
        return taskService.update(id, t);
    }

    @GetMapping("/tl/task")
    public List<Task> list(){ return taskService.list(); }

    @DeleteMapping("/tl/task/{id}")
    public String delete(@PathVariable Long id){
        taskService.delete(id);
        return "Deleted";
    }

    // SD LIMITED RIGHTS
    @GetMapping("/sd/task")
    public List<Task> sdList(){ return taskService.list(); }

    @PatchMapping("/sd/task/{id}/status")
    public Task updateStatus(@PathVariable Long id, @RequestBody Map<String,String> body){
        return taskService.updateStatus(id, body.get("status"));
    }
}
