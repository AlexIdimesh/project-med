package project.medods.progectmed.service.strategy;

import org.springframework.stereotype.Component;
import project.medods.dto.RepeatConfig;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DailyStrategy implements RepeatStrategy {

    @Override
    public boolean isRepeat(RepeatConfig repeatConfig) {
        return repeatConfig.getRepeatType() == RepeatConfig.RepeatTypeEnum.DAILY;
    }

    @Override
    public List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate) {
        List<LocalDateTime> dates = new ArrayList<>();
        int interval = config.getInterval();

        LocalDateTime endDate;
        if (config.getEndDate() != null) {
            endDate = config.getEndDate().atTime(23, 59, 59);
        } else {
            endDate = startDate.plusDays(30);
        }

        LocalDateTime current = startDate;
        while (!current.isAfter(endDate)) {
            dates.add(current);
            current = current.plusDays(interval);
        }

        return dates;
    }
}
