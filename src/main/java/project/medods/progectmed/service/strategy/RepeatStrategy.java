package project.medods.progectmed.service.strategy;

import project.medods.dto.RepeatConfig;

import java.time.LocalDateTime;
import java.util.List;

public interface RepeatStrategy {
    boolean isRepeat(RepeatConfig repeatConfig);
    List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate);
}
