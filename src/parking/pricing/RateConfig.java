package parking.pricing;

import parking.enums.SlotType;
import java.util.Map;

public class RateConfig {
    private final Map<SlotType, Double> rates;

    public RateConfig(Map<SlotType, Double> rates) {
        this.rates = rates;
    }

    public double getRate(SlotType slotType) {
        return rates.getOrDefault(slotType, 0.0);
    }
}
