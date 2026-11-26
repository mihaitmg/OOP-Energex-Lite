package opcom;

import com.fasterxml.jackson.annotation.JsonIgnore;

public final class GridLoadPredictionTimePoint extends MarketTimePoint {
  private Double quantity;

  @JsonIgnore
  private Double reservesRequiredMW;

  public GridLoadPredictionTimePoint() {
    super();
  }

  public GridLoadPredictionTimePoint(final int intervalIndex, final String interval,
                                     final Double quantity, final Double reservesRequiredMW) {
    super(intervalIndex, interval);
    this.quantity = quantity;
    this.reservesRequiredMW = reservesRequiredMW;
  }

  public Double getQuantity() {
    return quantity;
  }

  public Double getReservesRequiredMW() {
    return reservesRequiredMW;
  }

  public void setQuantity(final Double quantity) {
    this.quantity = quantity;
  }

  public void setReservesRequiredMW(final Double reservesRequiredMW) {
    this.reservesRequiredMW = reservesRequiredMW;
  }
}
