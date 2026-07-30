package uk.tw.energy.dto;

import java.math.BigDecimal;
import java.util.Map;

public record PricePlanComparisonsDTO(
        String pricePlanId,
        Map<String, BigDecimal> pricePlanComparisons
) {
}
