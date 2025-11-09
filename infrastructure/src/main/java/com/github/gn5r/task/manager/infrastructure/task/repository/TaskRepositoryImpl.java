package com.github.gn5r.task.manager.infrastructure.task.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.github.gn5r.task.manager.domain.task.Task;
import com.github.gn5r.task.manager.domain.task.TaskRepository;
import com.github.gn5r.task.manager.infrastructure.mybatis.mapper.TaskEntityMapper;
import com.github.gn5r.task.manager.infrastructure.task.mapper.TaskMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class TaskRepositoryImpl implements TaskRepository {

    private final TaskEntityMapper taskEntityMapper;
    private final TaskMapper taskMapper;

    @Override
    public List<Task> findAll() {
        return this.taskEntityMapper.selectAll().stream().map(this.taskMapper::toDomain).toList();
    }

    @Override
    public Optional<Task> findById(Integer id) {
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public void save(Task task) {
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    @Override
    public void update(Task task) {
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Integer id) {
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

}
