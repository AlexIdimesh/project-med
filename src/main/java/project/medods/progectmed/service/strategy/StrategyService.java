package project.medods.progectmed.service.strategy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.medods.dto.RepeatConfig;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StrategyService {

    private final List<RepeatStrategy> strategies;

    public RepeatStrategy getStrategy(RepeatConfig config) {
        return strategies.stream()
                .filter(strategy -> strategy.isRepeat(config))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No strategy found for repeat type: " + config.getRepeatType()));
    }

    public List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate) {
        if (config == null || config.getRepeatType() == RepeatConfig.RepeatTypeEnum.NONE) {
            return List.of();
        }
        RepeatStrategy strategy = getStrategy(config);
        return strategy.generateDates(config, startDate);
    }
}
