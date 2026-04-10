package project.medods.progectmed.util.strategy;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.service.strategy.NoneStrategy;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class NoneStrategyTest {

    private final NoneStrategy strategy = new NoneStrategy();

    @Test
    void testIsRepeat_returnsTrueWhenRepeatTypeIsNONE() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.NONE);

        assertTrue(strategy.isRepeat(config));
    }

    @Test
    void testIsRepeat_returnsFalseWhenRepeatTypeIsNotNONE() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);

        assertFalse(strategy.isRepeat(config));
    }

    @Test
    void testGenerateDates_returnsEmptyList() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.NONE);

        LocalDateTime startDate = LocalDateTime.of(2025, 10, 25, 10, 0, 0);

        List<LocalDateTime> dates = strategy.generateDates(config, startDate);

        assertTrue(dates.isEmpty());
    }
}
