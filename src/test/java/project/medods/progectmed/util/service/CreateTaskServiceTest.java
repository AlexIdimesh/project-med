package project.medods.progectmed.util.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.CreateTaskRequest;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.mapper.TaskMapper;
import project.medods.progectmed.model.Task;
import project.medods.progectmed.repositoty.TaskRepository;
import project.medods.progectmed.service.CreateTaskService;
import project.medods.progectmed.service.strategy.StrategyService;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class CreateTaskServiceTest {

    @Mock
    private StrategyService strategyService;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private CreateTaskService createTaskService;

    @Test
    void testCreateTask_whenNoRepeatConfig_createsSingleTask() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setRepeatConfig(null);
        request.setScheduledAt("2025-10-25T10:00:00Z");

        Task baseTask = new Task();
        baseTask.setScheduledAt(LocalDateTime.of(2025, 10, 25, 10, 0, 0));

        when(taskMapper.toEntity(request)).thenReturn(baseTask);
        when(strategyService.generateDates(null, baseTask.getScheduledAt())).thenReturn(List.of());

        createTaskService.createTask(request);

        ArgumentCaptor<List<Task>> captor = ArgumentCaptor.forClass(List.class);
        verify(taskRepository).saveAll(captor.capture());

        List<Task> savedTasks = captor.getValue();
        assertEquals(1, savedTasks.size());
    }

    @Test
    void testCreateTask_whenRepeatConfigHasDates_createsMultipleTasks() {
        CreateTaskRequest request = new CreateTaskRequest();
        RepeatConfig repeatConfig = new RepeatConfig();
        repeatConfig.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);
        request.setRepeatConfig(repeatConfig);
        request.setScheduledAt("2025-10-25T10:00:00Z");

        Task baseTask = new Task();
        baseTask.setScheduledAt(LocalDateTime.of(2025, 10, 25, 10, 0, 0));

        List<LocalDateTime> generatedDates = List.of(
                LocalDateTime.of(2025, 10, 25, 10, 0, 0),
                LocalDateTime.of(2025, 10, 26, 10, 0, 0),
                LocalDateTime.of(2025, 10, 27, 10, 0, 0)
        );

        when(taskMapper.toEntity(request)).thenReturn(baseTask);
        when(strategyService.generateDates(repeatConfig, baseTask.getScheduledAt())).thenReturn(generatedDates);

        createTaskService.createTask(request);

        ArgumentCaptor<List<Task>> captor = ArgumentCaptor.forClass(List.class);
        verify(taskRepository).saveAll(captor.capture());

        List<Task> savedTasks = captor.getValue();
        assertEquals(3, savedTasks.size());
    }
}
