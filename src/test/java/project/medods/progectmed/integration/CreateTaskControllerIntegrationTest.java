package project.medods.progectmed.integration;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import project.medods.dto.CreateTaskRequest;
import project.medods.progectmed.AbstractIntegrationTest;
import project.medods.progectmed.data.TaskTestData;
import project.medods.progectmed.model.Task;

import java.util.List;

class CreateTaskControllerIntegrationTest extends AbstractIntegrationTest {

    private static final String URL = "/api/tasks";

    private <T> ResponseEntity<T> callController(CreateTaskRequest request, ParameterizedTypeReference<T> responseType) {
        HttpEntity<CreateTaskRequest> entity = new HttpEntity<>(request);
        return restClient.exchange(URL, HttpMethod.POST, entity, responseType);
    }

    private void printSavedTasks(String strategyName) {
        System.out.println("\n=== " + strategyName + " ===");
        List<Task> tasks = taskRepository.findAll();
        System.out.println("Total tasks saved: " + tasks.size());
        for (Task task : tasks) {
            System.out.println("  Task: id=" + task.getId() +
                    ", title=" + task.getTitle() +
                    ", scheduledAt=" + task.getScheduledAt() +
                    ", status=" + task.getStatus());
        }
        System.out.println();
    }

    @Test
    void testNoneStrategy() {
        CreateTaskRequest request = TaskTestData.noneTask();

        ResponseEntity<Void> response = callController(request, new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        printSavedTasks("NONE Strategy - Single task");
        assertThat(taskRepository.findAll()).hasSize(1);
    }

    @Test
    void testDailyStrategy() {
        clearDatabase();
        CreateTaskRequest request = TaskTestData.dailyTask();

        ResponseEntity<Void> response = callController(request, new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        printSavedTasks("DAILY Strategy - Every 3rd day (30 days)");
        assertThat(taskRepository.findAll().size()).isGreaterThan(1);
    }

    @Test
    void testMonthlyStrategy() {
        clearDatabase();
        CreateTaskRequest request = TaskTestData.monthlyTask();

        ResponseEntity<Void> response = callController(request, new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        printSavedTasks("MONTHLY Strategy - 15th day each month (12 months)");
        assertThat(taskRepository.findAll().size()).isEqualTo(12);
    }

    @Test
    void testExplicitDatesStrategy() {
        clearDatabase();
        CreateTaskRequest request = TaskTestData.explicitDatesTask();

        ResponseEntity<Void> response = callController(request, new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        printSavedTasks("EXPLICIT_DATES Strategy - 3 specific dates");
        assertThat(taskRepository.findAll()).hasSize(3);
    }

    @Test
    void testParityEvenStrategy() {
        clearDatabase();
        CreateTaskRequest request = TaskTestData.parityEvenTask();

        ResponseEntity<Void> response = callController(request, new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        printSavedTasks("PARITY_DAYS Strategy - Even days (30 dates)");
        assertThat(taskRepository.findAll().size()).isGreaterThan(1);
    }

    @Test
    void testParityOddStrategy() {
        clearDatabase();
        CreateTaskRequest request = TaskTestData.parityOddTask();

        ResponseEntity<Void> response = callController(request, new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        printSavedTasks("PARITY_DAYS Strategy - Odd days (30 dates)");
        assertThat(taskRepository.findAll().size()).isGreaterThan(1);
    }
}
