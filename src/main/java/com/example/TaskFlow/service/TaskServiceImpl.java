package com.example.TaskFlow.service;


import com.example.TaskFlow.dto.TaskRequestDTO;
import com.example.TaskFlow.dto.TaskResponseDTO;
import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.exception.TaskNotFoundException;
import com.example.TaskFlow.mapper.TaskMapper;
import com.example.TaskFlow.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO dto) {

        Task task = mapper.toEntity(dto);

        Task savedTask = repository.save(task);

        return mapper.toResponse(savedTask);
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {

        Task task = repository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id : " + id));

        return mapper.toResponse(task);
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {

        Task existingTask = repository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id : " + id));

        existingTask.setTitle(dto.getTitle());
        existingTask.setDescription(dto.getDescription());
        existingTask.setPriority(dto.getPriority());
        existingTask.setStatus(dto.getStatus());
        existingTask.setDueDate(dto.getDueDate());

        Task updatedTask = repository.save(existingTask);

        return mapper.toResponse(updatedTask);
    }

    @Override
    public void deleteTask(Long id) {

        Task task = repository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id : " + id));

        repository.delete(task);
    }
}