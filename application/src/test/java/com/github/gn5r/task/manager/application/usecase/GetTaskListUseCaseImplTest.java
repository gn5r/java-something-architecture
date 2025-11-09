package com.github.gn5r.task.manager.application.usecase;

import com.github.gn5r.task.manager.application.usecase.dto.TaskDto;
import com.github.gn5r.task.manager.application.usecase.mapper.ApplicationTaskMapper;
import com.github.gn5r.task.manager.application.usecase.mapper.ApplicationTaskMapperImpl;
import com.github.gn5r.task.manager.domain.task.Priority;
import com.github.gn5r.task.manager.domain.task.Status;
import com.github.gn5r.task.manager.domain.task.Task;
import com.github.gn5r.task.manager.domain.task.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class GetTaskListUseCaseImplTest {

    @Mock
    private TaskRepository taskRepository;

    private ApplicationTaskMapper taskMapper;

    private GetTaskListUseCaseImpl taskUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        taskMapper = new ApplicationTaskMapperImpl();
        taskUseCase = new GetTaskListUseCaseImpl(taskRepository, taskMapper);
    }

    @Test
    void findAll_shouldReturnListOfTaskDto() {
        // Given
        Task task1 = new Task();
        task1.setId(1);
        task1.setTitle("Task 1");
        task1.setContent("Content 1");
        task1.setStartDate(LocalDate.of(2023, 1, 1));
        task1.setDueDate(LocalDate.of(2023, 1, 10));
        task1.setPriority(Priority.HIGH);
        task1.setStatus(Status.NOT_STARTED);

        Task task2 = new Task();
        task2.setId(2);
        task2.setTitle("Task 2");
        task2.setContent("Content 2");
        task2.setStartDate(LocalDate.of(2023, 2, 1));
        task2.setDueDate(LocalDate.of(2023, 2, 15));
        task2.setPriority(Priority.MEDIUM);
        task2.setStatus(Status.IN_PROGRESS);

        List<Task> domainTasks = Arrays.asList(task1, task2);

        when(taskRepository.findAll()).thenReturn(domainTasks);

        // When
        List<TaskDto> result = taskUseCase.findAll();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());

        TaskDto dto1 = result.get(0);
        assertEquals(1, dto1.getId());
        assertEquals("Task 1", dto1.getTitle());
        assertEquals("Content 1", dto1.getContent());
        assertEquals(LocalDate.of(2023, 1, 1), dto1.getStartDate());
        assertEquals(LocalDate.of(2023, 1, 10), dto1.getDueDate());
        assertEquals(Priority.HIGH, dto1.getPriority());
        assertEquals(Status.NOT_STARTED, dto1.getStatus());

        TaskDto dto2 = result.get(1);
        assertEquals(2, dto2.getId());
        assertEquals("Task 2", dto2.getTitle());
        assertEquals("Content 2", dto2.getContent());
        assertEquals(LocalDate.of(2023, 2, 1), dto2.getStartDate());
        assertEquals(LocalDate.of(2023, 2, 15), dto2.getDueDate());
        assertEquals(Priority.MEDIUM, dto2.getPriority());
        assertEquals(Status.IN_PROGRESS, dto2.getStatus());
    }
}
