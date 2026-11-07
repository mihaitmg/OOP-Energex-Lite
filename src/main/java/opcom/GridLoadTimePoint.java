package opcom;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class GridLoadTimePoint extends MarketTimePoint {
    private Double quantity;

    @JsonIgnore
    private Double reservesRequiredMW;

    public GridLoadTimePoint(int intervalIndex, String interval,
                             Double quantity, Double reservesRequiredMW) {
        super(intervalIndex, interval);
        this.quantity = quantity;
        this.reservesRequiredMW = reservesRequiredMW;
    }

    public GridLoadTimePoint() {
        super();
    };

    public Double getQuantity() {
        return quantity;
    }

    public Double getReservesRequiredMW() {
        return reservesRequiredMW;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setReservesRequiredMW(Double reservesRequiredMW) {
        this.reservesRequiredMW = reservesRequiredMW;
    }
}
