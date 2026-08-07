package com.example.TaskFlow.dto;

import com.example.TaskFlow.entity.Priority;
import com.example.TaskFlow.entity.Status;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskResponseDTO {

    private Long id;

    private String title;

    private String description;

    private Priority priority;

    private Status status;

    private LocalDate dueDate;
}