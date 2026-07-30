package uk.tw.energy.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class MeterReadingServiceTest {

    private MeterReadingService meterReadingService;

    @BeforeEach
    public void setUp() {
        meterReadingService = new MeterReadingService(new HashMap<>());
    }

    @Test
    public void givenMeterIdThatDoesNotExistShouldReturnNull() {
        assertThat(meterReadingService.getReadings("unknown-id")).isEqualTo(Optional.empty());
    }

    @Test
    public void givenMeterReadingThatExistsShouldReturnMeterReadings() {
        List<uk.tw.energy.domain.ElectricityReading> readings = java.util.Collections.singletonList(
                new uk.tw.energy.domain.ElectricityReading(java.time.Instant.now(), java.math.BigDecimal.ONE));
        meterReadingService.storeReadings("random-id", readings);
        assertThat(meterReadingService.getReadings("random-id")).isEqualTo(Optional.of(readings));
    }
}
