package project.medods.progectmed.util.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import project.medods.dto.RepeatConfig;
import project.medods.progectmed.service.strategy.RepeatStrategy;
import project.medods.progectmed.service.strategy.StrategyService;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class StrategyServiceTest {

    @Mock
    private RepeatStrategy dailyStrategy;

    @Mock
    private RepeatStrategy noneStrategy;

    @InjectMocks
    private StrategyService strategyService;

    @Test
    void testGenerateDates_whenConfigIsNull_returnsEmptyList() {
        List<LocalDateTime> result = strategyService.generateDates(null, LocalDateTime.now());

        assertTrue(result.isEmpty());
        verifyNoInteractions(dailyStrategy, noneStrategy);
    }

    @Test
    void testGenerateDates_whenRepeatTypeIsNONE_returnsEmptyList() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.NONE);

        List<LocalDateTime> result = strategyService.generateDates(config, LocalDateTime.now());

        assertTrue(result.isEmpty());
        verifyNoInteractions(dailyStrategy, noneStrategy);
    }

    @Test
    void testGenerateDates_whenRepeatTypeIsDAILY_callsStrategyGenerateDates() {
        RepeatConfig config = new RepeatConfig();
        config.setRepeatType(RepeatConfig.RepeatTypeEnum.DAILY);
        LocalDateTime startDate = LocalDateTime.now();
        List<LocalDateTime> expectedDates = List.of(startDate);

        when(dailyStrategy.isRepeat(config)).thenReturn(true);
        when(dailyStrategy.generateDates(config, startDate)).thenReturn(expectedDates);

        List<RepeatStrategy> strategies = List.of(dailyStrategy, noneStrategy);
        StrategyService service = new StrategyService(strategies);

        List<LocalDateTime> result = service.generateDates(config, startDate);

        assertEquals(expectedDates, result);
        verify(dailyStrategy).generateDates(config, startDate);
    }
}
