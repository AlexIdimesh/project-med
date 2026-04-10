package project.medods.progectmed.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import project.medods.dto.CreateTaskRequest;
import project.medods.progectmed.enums.TaskStatus;
import project.medods.progectmed.model.Task;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class TaskMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(source = "status", target = "status", qualifiedByName = "statusToTaskStatus")
    public abstract Task toEntity(CreateTaskRequest request);

    @Named("statusToTaskStatus")
    protected TaskStatus statusToTaskStatus(CreateTaskRequest.StatusEnum status) {
        if (status == null) return TaskStatus.NEW;
        return switch (status) {
            case IN_PROGRESS -> TaskStatus.IN_PROGRESS;
            case COMPLETED -> TaskStatus.COMPLETED;
            case CANCELLED -> TaskStatus.CANCELLED;
            default -> TaskStatus.NEW;
        };
    }
}
