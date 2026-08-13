package com.example.TaskFlow.service;


import com.example.TaskFlow.dto.TaskRequestDTO;
import com.example.TaskFlow.dto.TaskResponseDTO;
import com.example.TaskFlow.entity.Priority;
import com.example.TaskFlow.entity.Status;
import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.exception.TaskNotFoundException;
import com.example.TaskFlow.mapper.TaskMapper;
import com.example.TaskFlow.repository.TaskRepository;
import com.example.TaskFlow.specification.TaskSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Set;


@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;
    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of(
                    "id",
                    "title",
                    "priority",
                    "status",
                    "dueDate"
            );

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO dto) {

        Task task = mapper.toEntity(dto);

        Task savedTask = repository.save(task);

        return mapper.toResponse(savedTask);
    }

    @Override
    public Page<TaskResponseDTO> getAllTasks(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword,
            Priority priority,
            Status status) {

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size < 1 || size > 50) {
            throw new IllegalArgumentException("Page size must be between 1 and 50");
        }

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field: " + sortBy
            );
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {

            throw new IllegalArgumentException(
                    "Direction must be 'asc' or 'desc'"
            );
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Task> specification =
                Specification.where(
                                TaskSpecification.hasKeyword(keyword)
                        )
                        .and(TaskSpecification.hasPriority(priority))
                        .and(TaskSpecification.hasStatus(status));

        Page<Task> tasks = repository.findAll(
                specification,
                pageable
        );

        return tasks.map(mapper::toResponse);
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