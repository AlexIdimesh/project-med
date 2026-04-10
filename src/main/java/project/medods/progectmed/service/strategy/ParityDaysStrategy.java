package project.medods.progectmed.service.strategy;

import static project.medods.progectmed.util.Constant.EVEN;
import static project.medods.progectmed.util.Constant.ODD;

import org.springframework.stereotype.Component;
import project.medods.dto.RepeatConfig;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class ParityDaysStrategy implements RepeatStrategy {

    @Override
    public boolean isRepeat(RepeatConfig repeatConfig) {
        return repeatConfig.getRepeatType() == RepeatConfig.RepeatTypeEnum.PARITY_DAYS;
    }

    @Override
    public List<LocalDateTime> generateDates(RepeatConfig config, LocalDateTime startDate) {
        List<LocalDateTime> dates = new ArrayList<>();
        String parity = config.getParity().getValue();

        int maxDays = 30;
        int daysChecked = 0;

        LocalDateTime current = startDate;

        while (daysChecked < maxDays) {
            int dayOfMonth = current.getDayOfMonth();
            boolean isEven = dayOfMonth % 2 == 0;
            if ((EVEN.equals(parity) && isEven) || (ODD.equals(parity) && !isEven)) {
                dates.add(current);
            }
            current = current.plusDays(1);
            daysChecked++;
        }

        return dates;
    }
}
