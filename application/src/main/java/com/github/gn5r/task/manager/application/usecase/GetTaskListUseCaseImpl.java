package com.github.gn5r.task.manager.application.usecase;

import com.github.gn5r.task.manager.application.usecase.dto.TaskDto;
import com.github.gn5r.task.manager.application.usecase.mapper.ApplicationTaskMapper;
import com.github.gn5r.task.manager.domain.task.Task;
import com.github.gn5r.task.manager.domain.task.TaskRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GetTaskListUseCaseImpl implements GetTaskListUseCase {

    private final TaskRepository taskRepository;
    private final ApplicationTaskMapper taskMapper;

    @Override
    public List<TaskDto> findAll() {
        List<Task> tasks = this.taskRepository.findAll();
        return tasks.stream()
                .map(this.taskMapper::toDto)
                .collect(Collectors.toList());
    }
}
