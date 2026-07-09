package com.naveensandhyala.taskmanager.repository;

import com.naveensandhyala.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwner(String owner);
    List<Task> findByOwnerAndCompleted(String owner, boolean completed);
}
