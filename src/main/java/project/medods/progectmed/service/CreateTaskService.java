package project.medods.progectmed.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.medods.dto.CreateTaskRequest;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.mapper.TaskMapper;
import project.medods.progectmed.model.Task;
import project.medods.progectmed.repositoty.TaskRepository;
import project.medods.progectmed.service.strategy.StrategyService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateTaskService {

    private final StrategyService strategyService;
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public void createTask(CreateTaskRequest request) {
        RepeatConfig repeatConfig = request.getRepeatConfig();

        Task baseTask = taskMapper.toEntity(request);
        LocalDateTime scheduledAt = baseTask.getScheduledAt();

        List<LocalDateTime> dates = strategyService.generateDates(repeatConfig, scheduledAt);
        List<LocalDateTime> datesToCreate = dates.isEmpty() ? List.of(scheduledAt) : dates;

        List<Task> tasks = datesToCreate.stream()
                .map(date -> {
                    Task task = taskMapper.toEntity(request);
                    task.setScheduledAt(date);
                    return task;
                })
                .toList();

        taskRepository.saveAll(tasks);
    }
}
