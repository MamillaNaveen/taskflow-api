package com.example.TaskFlow.mapper;


import com.example.TaskFlow.dto.TaskRequestDTO;
import com.example.TaskFlow.dto.TaskResponseDTO;
import com.example.TaskFlow.entity.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task toEntity(TaskRequestDTO dto);

    TaskResponseDTO toResponse(Task task);
}