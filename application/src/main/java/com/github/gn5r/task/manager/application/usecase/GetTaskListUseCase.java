package com.github.gn5r.task.manager.application.usecase;

import com.github.gn5r.task.manager.application.usecase.dto.TaskDto; // Import TaskDto

import java.util.List;

public interface GetTaskListUseCase {

    List<TaskDto> findAll(); // Change return type to List<TaskDto>
}
