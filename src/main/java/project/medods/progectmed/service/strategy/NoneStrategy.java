package project.medods.progectmed.service.strategy;

import org.springframework.stereotype.Component;
import project.medods.dto.RepeatConfig;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class NoneStrategy implements RepeatStrategy {

    @Override
    public boolean isRepeat(RepeatConfig repeatConfig) {
        return repeatConfig.getRepeatType() == RepeatConfig.RepeatTypeEnum.NONE;
    }

    @Override
    public List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate) {
        return List.of();
    }
}
