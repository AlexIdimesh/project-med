package project.medods.progectmed.util.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.service.strategy.DailyStrategy;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class DailyStrategyTest {

    private final DailyStrategy strategy = new DailyStrategy();

    @Test
    void testIsRepeat_returnsTrueWhenRepeatTypeIsDAILY() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);

        assertTrue(strategy.isRepeat(config));
    }

    @Test
    void testIsRepeat_returnsFalseWhenRepeatTypeIsNotDAILY() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.MONTHLY);

        assertFalse(strategy.isRepeat(config));
    }

    @Test
    void testGenerateDates_withInterval2_generatesEverySecondDay() {
        RepeatConfig config = new RepeatConfig();
        config.setInterval(2);
        config.setEndDate(null);

        LocalDateTime startDate = LocalDateTime.of(2025, 10, 25, 10, 0, 0);

        List<LocalDateTime> dates = strategy.generateDates(config, startDate);

        assertEquals(16, dates.size());
        assertEquals(LocalDateTime.of(2025, 10, 25, 10, 0, 0), dates.get(0));
        assertEquals(LocalDateTime.of(2025, 10, 27, 10, 0, 0), dates.get(1));
        assertEquals(LocalDateTime.of(2025, 10, 29, 10, 0, 0), dates.get(2));
    }
}
