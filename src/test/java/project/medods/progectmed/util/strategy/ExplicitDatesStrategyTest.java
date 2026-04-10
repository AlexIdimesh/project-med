package project.medods.progectmed.util.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.service.strategy.ExplicitDatesStrategy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ExplicitDatesStrategyTest {

    private final ExplicitDatesStrategy strategy = new ExplicitDatesStrategy();

    @Test
    void testIsRepeat_returnsTrueWhenRepeatTypeIsEXPLICIT_DATES() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.EXPLICIT_DATES);

        assertTrue(strategy.isRepeat(config));
    }

    @Test
    void testIsRepeat_returnsFalseWhenRepeatTypeIsNotEXPLICIT_DATES() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);

        assertFalse(strategy.isRepeat(config));
    }

    @Test
    void testGenerateDates_returnsOnlyDatesAfterOrEqualStartDate() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.EXPLICIT_DATES);
        config.setExplicitDates(List.of(
                LocalDate.of(2025, 10, 20),
                LocalDate.of(2025, 10, 25),
                LocalDate.of(2025, 10, 30)
        ));

        LocalDateTime startDate = LocalDateTime.of(2025, 10, 25, 10, 0, 0);

        List<LocalDateTime> dates = strategy.generateDates(config, startDate);

        assertEquals(2, dates.size());
        assertEquals(LocalDateTime.of(2025, 10, 25, 10, 0, 0), dates.get(0));
        assertEquals(LocalDateTime.of(2025, 10, 30, 10, 0, 0), dates.get(1));
    }
}
