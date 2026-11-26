package opcom;

import com.fasterxml.jackson.annotation.JsonIgnore;

public final class GridLoadPredictionTimePoint extends MarketTimePoint {
  private static final double MIN_VALUE = 0.0;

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

  @Override
  public String validate(final Double previousValue) {
    if (quantity == null) {
      return "Quantity is null; interval skipped.";
    }
    if (quantity < MIN_VALUE) {
      return "Quantity " + quantity
              + " is below the minimum allowed value 0; interval skipped.";
    }
    if (reservesRequiredMW == null) {
      return "ReservesRequiredMW is null; interval skipped.";
    }
    if (reservesRequiredMW <= MIN_VALUE) {
      return "ReservesRequiredMW " + reservesRequiredMW
              + " is not positive; interval skipped.";
    }
    return null;
  }

  @Override
  public boolean hasData() {
    return quantity != null && reservesRequiredMW != null;
  }
}
