package com.naveensandhyala.taskmanager.service;

import com.naveensandhyala.taskmanager.model.Task;
import com.naveensandhyala.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getTasksForUser(String owner) {
        return taskRepository.findByOwner(owner);
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, String owner, Task updated) {
        Task existing = taskRepository.findById(id)
                .filter(t -> t.getOwner().equals(owner))
                .orElseThrow(() -> new NoSuchElementException("Task not found for this user"));

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setCompleted(updated.isCompleted());
        return taskRepository.save(existing);
    }

    public void deleteTask(Long id, String owner) {
        Task existing = taskRepository.findById(id)
                .filter(t -> t.getOwner().equals(owner))
                .orElseThrow(() -> new NoSuchElementException("Task not found for this user"));
        taskRepository.delete(existing);
    }
}
