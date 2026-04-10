package project.medods.progectmed.service.strategy;

import org.springframework.stereotype.Component;
import project.medods.dto.RepeatConfig;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExplicitDatesStrategy implements RepeatStrategy {

    @Override
    public boolean isRepeat(RepeatConfig repeatConfig) {
        return repeatConfig.getRepeatType() == RepeatConfig.RepeatTypeEnum.EXPLICIT_DATES;
    }

    @Override
    public List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate) {
        List<LocalDateTime> dates = new ArrayList<>();
        List<LocalDate> explicitDates = config.getExplicitDates();

        if (explicitDates != null) {
            for (LocalDate date : explicitDates) {
                LocalDateTime dateTime = date.atTime(startDate.getHour(), startDate.getMinute(), startDate.getSecond());
                if (!dateTime.isBefore(startDate)) {
                    dates.add(dateTime);
                }
            }
        }
        return dates;
    }
}
