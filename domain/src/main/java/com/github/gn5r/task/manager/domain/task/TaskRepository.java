package com.github.gn5r.task.manager.domain.task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    public List<Task> findAll();

    public Optional<Task> findById(Integer id);

    public void save(Task task);

    public void update(Task task);

    public void delete(Integer id);
}
