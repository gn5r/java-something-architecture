package com.github.gn5r.task.manager.task.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.github.gn5r.task.manager.application.usecase.GetTaskListUseCase;
import com.github.gn5r.task.manager.application.usecase.dto.TaskDto;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TaskListController {

    private final GetTaskListUseCase taskUseCase;

    @ModelAttribute("tasks")
    public List<TaskDto> getTasks() {
        return this.taskUseCase.findAll();
    }

    @GetMapping({ "", "/" })
    public String index() {
        return "index";
    }
}
