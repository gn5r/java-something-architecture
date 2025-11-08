package com.github.gn5r.task.manager.domain.task;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Task {

    private Integer id;
    private String title;
    private String content;
    private LocalDate startDate;
    private LocalDate dueDate;
    private Priority priority;
    private Status status;
}
