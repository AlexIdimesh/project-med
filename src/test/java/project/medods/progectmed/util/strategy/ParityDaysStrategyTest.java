package project.medods.progectmed.util.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.service.strategy.ParityDaysStrategy;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ParityDaysStrategyTest {

    private final ParityDaysStrategy strategy = new ParityDaysStrategy();

    @Test
    void testIsRepeat_returnsTrueWhenRepeatTypeIsPARITY_DAYS() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.PARITY_DAYS);

        assertTrue(strategy.isRepeat(config));
    }

    @Test
    void testIsRepeat_returnsFalseWhenRepeatTypeIsNotPARITY_DAYS() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);

        assertFalse(strategy.isRepeat(config));
    }

    @Test
    void testGenerateDates_withEvenParity_returnsOnlyEvenDays() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.PARITY_DAYS);
        config.setParity(RepeatConfig.ParityEnum.EVEN);

        LocalDateTime startDate = LocalDateTime.of(2025, 10, 25, 10, 0, 0);

        List<LocalDateTime> dates = strategy.generateDates(config, startDate);

        assertEquals(14, dates.size());
        assertEquals(LocalDateTime.of(2025, 10, 26, 10, 0, 0), dates.get(0));
        assertEquals(LocalDateTime.of(2025, 10, 28, 10, 0, 0), dates.get(1));
        assertEquals(LocalDateTime.of(2025, 10, 30, 10, 0, 0), dates.get(2));
    }
}
