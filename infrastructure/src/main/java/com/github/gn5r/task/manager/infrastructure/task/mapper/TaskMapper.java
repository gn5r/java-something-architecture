package com.github.gn5r.task.manager.infrastructure.task.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.github.gn5r.task.manager.domain.task.Priority;
import com.github.gn5r.task.manager.domain.task.Status;
import com.github.gn5r.task.manager.domain.task.Task;
import com.github.gn5r.task.manager.infrastructure.mybatis.entity.TaskEntity;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @BeanMapping(unmappedSourcePolicy = ReportingPolicy.IGNORE)
    Task toDomain(TaskEntity entity);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deletedFlag", ignore = true)
    TaskEntity toEntity(Task task);

    default Priority stringToPriority(String label) {
        return Priority.labelOf(label);
    }

    default String priorityToString(Priority priority) {
        return priority.getLabel();
    }

    default Status stringToStatus(String label) {
        return Status.labelOf(label);
    }

    default String statusToString(Status status) {
        return status.getLabel();
    }
}
