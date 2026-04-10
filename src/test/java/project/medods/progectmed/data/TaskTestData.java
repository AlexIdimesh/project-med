package project.medods.progectmed.data;

import project.medods.dto.CreateTaskRequest;
import project.medods.dto.RepeatConfig;

import java.time.LocalDate;
import java.util.List;

public class TaskTestData {

    private static final String BASE_TITLE = "Test Task";
    private static final String BASE_DESCRIPTION = "Test Description";
    private static final String SCHEDULED_AT = "2025-10-25T10:00:00";

    public static CreateTaskRequest noneTask() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.NONE);

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle(BASE_TITLE + " - NONE");
        request.setDescription(BASE_DESCRIPTION);
        request.setStatus(CreateTaskRequest.StatusEnum.NEW);
        request.setScheduledAt(SCHEDULED_AT);
        request.setRepeatConfig(config);
        return request;
    }

    public static CreateTaskRequest dailyTask() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);
        config.setInterval(3);

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle(BASE_TITLE + " - DAILY (interval=3)");
        request.setDescription(BASE_DESCRIPTION);
        request.setStatus(CreateTaskRequest.StatusEnum.NEW);
        request.setScheduledAt(SCHEDULED_AT);
        request.setRepeatConfig(config);
        return request;
    }

    public static CreateTaskRequest monthlyTask() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.MONTHLY);
        config.setDayOfMonth(15);

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle(BASE_TITLE + " - MONTHLY (day=15)");
        request.setDescription(BASE_DESCRIPTION);
        request.setStatus(CreateTaskRequest.StatusEnum.NEW);
        request.setScheduledAt(SCHEDULED_AT);
        request.setRepeatConfig(config);
        return request;
    }

    public static CreateTaskRequest explicitDatesTask() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.EXPLICIT_DATES);
        config.setExplicitDates(List.of(
                LocalDate.of(2025, 10, 25),
                LocalDate.of(2025, 11, 1),
                LocalDate.of(2025, 12, 10)
        ));

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle(BASE_TITLE + " - EXPLICIT_DATES");
        request.setDescription(BASE_DESCRIPTION);
        request.setStatus(CreateTaskRequest.StatusEnum.NEW);
        request.setScheduledAt(SCHEDULED_AT);
        request.setRepeatConfig(config);
        return request;
    }

    public static CreateTaskRequest parityEvenTask() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.PARITY_DAYS);
        config.setParity(RepeatConfig.ParityEnum.EVEN);

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle(BASE_TITLE + " - PARITY_DAYS (EVEN)");
        request.setDescription(BASE_DESCRIPTION);
        request.setStatus(CreateTaskRequest.StatusEnum.NEW);
        request.setScheduledAt(SCHEDULED_AT);
        request.setRepeatConfig(config);
        return request;
    }

    public static CreateTaskRequest parityOddTask() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.PARITY_DAYS);
        config.setParity(RepeatConfig.ParityEnum.ODD);

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle(BASE_TITLE + " - PARITY_DAYS (ODD)");
        request.setDescription(BASE_DESCRIPTION);
        request.setStatus(CreateTaskRequest.StatusEnum.NEW);
        request.setScheduledAt(SCHEDULED_AT);
        request.setRepeatConfig(config);
        return request;
    }
}
