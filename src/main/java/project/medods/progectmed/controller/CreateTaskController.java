package project.medods.progectmed.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import project.medods.controller.TaskApi;
import project.medods.dto.CreateTaskRequest;
import project.medods.progectmed.service.CreateTaskService;

@RestController
@RequiredArgsConstructor
public class CreateTaskController implements TaskApi {

    private final CreateTaskService createTaskService;

    @Override
    public ResponseEntity<Void> createTask(CreateTaskRequest createTaskRequest) {
        createTaskService.createTask(createTaskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
