package com.naveensandhyala.taskmanager.controller;

import com.naveensandhyala.taskmanager.dto.TaskRequest;
import com.naveensandhyala.taskmanager.model.Task;
import com.naveensandhyala.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getMyTasks(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(taskService.getTasksForUser(user.getUsername()));
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@AuthenticationPrincipal UserDetails user,
                                            @Valid @RequestBody TaskRequest request) {
        Task task = new Task(request.getTitle(), request.getDescription(), user.getUsername());
        task.setCompleted(request.isCompleted());
        return ResponseEntity.ok(taskService.createTask(task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@AuthenticationPrincipal UserDetails user,
                                            @PathVariable Long id,
                                            @Valid @RequestBody TaskRequest request) {
        Task updated = new Task(request.getTitle(), request.getDescription(), user.getUsername());
        updated.setCompleted(request.isCompleted());
        return ResponseEntity.ok(taskService.updateTask(id, user.getUsername(), updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@AuthenticationPrincipal UserDetails user,
                                            @PathVariable Long id) {
        taskService.deleteTask(id, user.getUsername());
        return ResponseEntity.noContent().build();
    }
}
