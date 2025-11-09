package com.github.gn5r.task.manager.application.usecase.mapper;

import org.mapstruct.Mapper;

import com.github.gn5r.task.manager.application.usecase.dto.TaskDto;
import com.github.gn5r.task.manager.domain.task.Task;

@Mapper(componentModel = "spring")
public interface ApplicationTaskMapper {

    TaskDto toDto(Task task);

    Task toDomain(TaskDto taskDto);
}
