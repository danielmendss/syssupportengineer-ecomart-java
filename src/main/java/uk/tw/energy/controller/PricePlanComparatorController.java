package uk.tw.energy.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uk.tw.energy.dto.PricePlanComparisonsDTO;
import uk.tw.energy.dto.PricePlanRecommendationDTO;
import uk.tw.energy.service.PricePlanService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/price-plans")
public class PricePlanComparatorController {


    private final PricePlanService pricePlanService;

    public PricePlanComparatorController(PricePlanService pricePlanService) {
        this.pricePlanService = pricePlanService;
    }

    @GetMapping("/compare-all/{smartMeterId}")
    public ResponseEntity<PricePlanComparisonsDTO> calculatedCostForEachPricePlan(@PathVariable String smartMeterId) {
        Optional<PricePlanComparisonsDTO> comparisons = pricePlanService.getComparisonsDTO(smartMeterId);
        return comparisons.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/recommend/{smartMeterId}")
    public ResponseEntity<List<PricePlanRecommendationDTO>> recommendCheapestPricePlans(@PathVariable String smartMeterId,
                                                                                        @RequestParam(value = "limit", required = false) Integer limit) {
        Optional<List<PricePlanRecommendationDTO>> recommendations = pricePlanService.getCheapestPricePlansDTO(smartMeterId, limit);
        return recommendations.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
