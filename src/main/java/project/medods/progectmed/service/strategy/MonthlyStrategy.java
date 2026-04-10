package project.medods.progectmed.service.strategy;

import org.springframework.stereotype.Component;
import project.medods.dto.RepeatConfig;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class MonthlyStrategy implements RepeatStrategy {

    @Override
    public boolean isRepeat(RepeatConfig repeatConfig) {
        return repeatConfig.getRepeatType() == RepeatConfig.RepeatTypeEnum.MONTHLY;
    }

    @Override
    public List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate) {
        List<LocalDateTime> dates = new ArrayList<>();
        int dayOfMonth = config.getDayOfMonth();
        int monthsAhead = 12;

        LocalDateTime current = startDate.withDayOfMonth(1);
        if (current.isBefore(startDate)) {
            current = current.plusMonths(1);
        }

        for (int i = 0; i < monthsAhead; i++) {
            int lastDayOfMonth = current.toLocalDate().lengthOfMonth();
            int targetDay = Math.min(dayOfMonth, lastDayOfMonth);

            LocalDateTime next = current.withDayOfMonth(targetDay)
                    .withHour(startDate.getHour())
                    .withMinute(startDate.getMinute())
                    .withSecond(startDate.getSecond());

            dates.add(next);
            current = current.plusMonths(1);
        }
        return dates;
    }
}
