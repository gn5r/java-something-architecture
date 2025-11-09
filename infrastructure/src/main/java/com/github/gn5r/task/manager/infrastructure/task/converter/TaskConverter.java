package com.github.gn5r.task.manager.infrastructure.task.converter;

import com.github.gn5r.task.manager.domain.task.Priority;
import com.github.gn5r.task.manager.domain.task.Status;
import com.github.gn5r.task.manager.domain.task.Task;
import com.github.gn5r.task.manager.infrastructure.mybatis.entity.TaskEntity;

public final class TaskConverter {

    public static Task toDomain(TaskEntity entity) {
        if (entity == null) {
            return null;
        }

        Task task = new Task();
        task.setId(entity.getId());
        task.setTitle(entity.getTitle());
        task.setContent(entity.getContent());
        task.setStartDate(entity.getStartDate());
        task.setDueDate(entity.getDueDate());
        task.setPriority(Priority.labelOf(entity.getPriority()));
        task.setStatus(Status.labelOf(entity.getStatus()));

        return task;
    }

    public static TaskEntity toEntity(Task task) {
        if (task == null) {
            return null;
        }

        TaskEntity entity = new TaskEntity();
        entity.setId(task.getId());
        entity.setTitle(task.getTitle());
        entity.setContent(task.getContent());
        entity.setStartDate(task.getStartDate());
        entity.setDueDate(task.getDueDate());
        entity.setPriority(task.getPriority().getLabel());
        entity.setStatus(task.getStatus().getLabel());

        return entity;
    }
}
