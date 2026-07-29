package uk.tw.energy.dto;

import java.math.BigDecimal;

public record PricePlanRecommendationDTO(
        String planName,
        BigDecimal cost
) {
}
