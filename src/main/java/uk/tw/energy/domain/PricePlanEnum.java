package uk.tw.energy.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public enum PricePlanEnum {

    MOST_EVIL_PRICE_PLAN_ID("price-plan-0","Dr Evil's Dark Energy", BigDecimal.TEN),
    RENEWABLES_PRICE_PLAN_ID("price-plan-1","The Green Eco", BigDecimal.valueOf(2)),
    STANDARD_PRICE_PLAN_ID("price-plan-2","Power for Everyone", BigDecimal.ONE);

    @JsonProperty(value = "pricePlanId")
    private final String id;

    private final String planName;
    private final BigDecimal unitRate;

    PricePlanEnum(String id, String planName, BigDecimal unitRate) {
        this.id = id;
        this.planName = planName;
        this.unitRate = unitRate;
    }

    public String getId() {
        return id;
    }

    public String getPlanName() {
        return planName;
    }

    public BigDecimal getUnitRate() {
        return unitRate;
    }
}
