package project.medods.progectmed;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;
import project.medods.progectmed.containers.EnableTestcontainers;
import project.medods.progectmed.repositoty.TaskRepository;

@EnableTestcontainers
@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles({"it"})
public class AbstractIntegrationTest {

    @Autowired
    protected TestRestTemplate restClient;
    @Autowired
    protected TaskRepository taskRepository;

    @BeforeEach
    public void clearDatabase() {
        taskRepository.deleteAll();
    }
}
