package com.example.TaskFlow.service;




import com.example.TaskFlow.dto.TaskRequestDTO;
import com.example.TaskFlow.dto.TaskResponseDTO;
import com.example.TaskFlow.entity.Priority;
import com.example.TaskFlow.entity.Status;
import org.springframework.data.domain.Page;

public interface TaskService {

    TaskResponseDTO createTask(TaskRequestDTO dto);

    Page<TaskResponseDTO> getAllTasks(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword,
            Priority priority,
            Status status
    );
    TaskResponseDTO getTaskById(Long id);

    TaskResponseDTO updateTask(Long id, TaskRequestDTO dto);

    void deleteTask(Long id);
}
