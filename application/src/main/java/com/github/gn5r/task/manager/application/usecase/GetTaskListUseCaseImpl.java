package com.github.gn5r.task.manager.application.usecase;

import com.github.gn5r.task.manager.application.usecase.dto.TaskDto;
import com.github.gn5r.task.manager.domain.task.Task;
import com.github.gn5r.task.manager.domain.task.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GetTaskListUseCaseImpl implements GetTaskListUseCase {

    private final TaskRepository taskRepository;

    public GetTaskListUseCaseImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<TaskDto> findAll() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private TaskDto convertToDto(Task task) {
        TaskDto dto = new TaskDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setContent(task.getContent());
        dto.setStartDate(task.getStartDate());
        dto.setDueDate(task.getDueDate());
        dto.setPriority(task.getPriority());
        dto.setStatus(task.getStatus());
        return dto;
    }
}
