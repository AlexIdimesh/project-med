package project.medods.progectmed.util.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.service.strategy.MonthlyStrategy;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class MonthlyStrategyTest {

    private final MonthlyStrategy strategy = new MonthlyStrategy();

    @Test
    void testIsRepeat_returnsTrueWhenRepeatTypeIsMONTHLY() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.MONTHLY);

        assertTrue(strategy.isRepeat(config));
    }

    @Test
    void testIsRepeat_returnsFalseWhenRepeatTypeIsNotMONTHLY() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);

        assertFalse(strategy.isRepeat(config));
    }

    @Test
    void testGenerateDates_generates12MonthsFromStartDate() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.MONTHLY);
        config.setDayOfMonth(15);

        LocalDateTime startDate = LocalDateTime.of(2025, 10, 25, 10, 0, 0);

        List<LocalDateTime> dates = strategy.generateDates(config, startDate);

        assertEquals(12, dates.size());
        assertEquals(LocalDateTime.of(2025, 11, 15, 10, 0, 0), dates.get(0));
        assertEquals(LocalDateTime.of(2025, 12, 15, 10, 0, 0), dates.get(1));
        assertEquals(LocalDateTime.of(2026, 10, 15, 10, 0, 0), dates.get(11));
    }
}
