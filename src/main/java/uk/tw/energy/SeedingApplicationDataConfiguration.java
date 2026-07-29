package uk.tw.energy;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import uk.tw.energy.domain.ElectricityReading;
import uk.tw.energy.domain.PricePlan;
import uk.tw.energy.domain.PricePlanEnum;
import uk.tw.energy.generator.ElectricityReadingsGenerator;

import java.util.*;
import java.util.stream.Collectors;


@Configuration
public class SeedingApplicationDataConfiguration {

    @Bean
    public List<PricePlan> pricePlans() {
        return Arrays.stream(PricePlanEnum.values())
                .map(enumPlan -> new PricePlan(
                        enumPlan.getId(),
                        enumPlan.getPlanName(),
                        enumPlan.getUnitRate(),
                        Collections.emptyList()
                ))
                .collect(Collectors.toList());
    }

    @Bean
    public Map<String, List<ElectricityReading>> perMeterElectricityReadings() {
        final Map<String, List<ElectricityReading>> readings = new HashMap<>();
        final ElectricityReadingsGenerator electricityReadingsGenerator = new ElectricityReadingsGenerator();
        smartMeterToPricePlanAccounts()
                .keySet()
                .forEach(smartMeterId -> readings.put(smartMeterId, electricityReadingsGenerator.generate(20)));
        return readings;
    }

    @Bean
    public Map<String, String> smartMeterToPricePlanAccounts() {
        return Map.of(
                "smart-meter-0", PricePlanEnum.MOST_EVIL_PRICE_PLAN_ID.getId(),
                "smart-meter-1", PricePlanEnum.RENEWABLES_PRICE_PLAN_ID.getId(),
                "smart-meter-2", PricePlanEnum.MOST_EVIL_PRICE_PLAN_ID.getId(),
                "smart-meter-3", PricePlanEnum.STANDARD_PRICE_PLAN_ID.getId(),
                "smart-meter-4", PricePlanEnum.RENEWABLES_PRICE_PLAN_ID.getId()
        );
    }

    @Bean
    @Primary
    public ObjectMapper objectMapper(Jackson2ObjectMapperBuilder builder) {
        ObjectMapper objectMapper = builder.createXmlMapper(false).build();
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        return objectMapper;
    }
}
