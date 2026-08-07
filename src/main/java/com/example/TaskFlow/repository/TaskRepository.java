package com.example.TaskFlow.repository;


import com.example.TaskFlow.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}