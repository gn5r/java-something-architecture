package com.github.gn5r.task.manager.application.usecase.dto;

import com.github.gn5r.task.manager.domain.task.Priority;
import com.github.gn5r.task.manager.domain.task.Status;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskDto {

    private Integer id;
    private String title;
    private String content;
    private LocalDate startDate;
    private LocalDate dueDate;
    private Priority priority;
    private Status status;
}
