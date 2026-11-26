package opcom;

import com.fasterxml.jackson.annotation.JsonIgnore;

public final class GridLoadTimePoint extends MarketTimePoint {
  private static final double MIN_QUANTITY = 0.0;
  private static final double MAX_DELTA = 10000.0;

  private Double quantity;

  @JsonIgnore
  private Double reservesRequiredMW;

  public GridLoadTimePoint(final int intervalIndex, final String interval,
                           final Double quantity, final Double reservesRequiredMW) {
    super(intervalIndex, interval);
    this.quantity = quantity;
    this.reservesRequiredMW = reservesRequiredMW;
  }

  public GridLoadTimePoint() {
    super();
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
    if (quantity < MIN_QUANTITY) {
      return "Quantity " + quantity
              + " is below the minimum allowed value 0; interval skipped.";
    }
    if (previousValue != null && Math.abs(quantity - previousValue) > MAX_DELTA) {
      return "Quantity change exceeds 10000 MW compared with the previous interval;"
              + " interval skipped.";
    }
    return null;
  }

  @Override
  public boolean hasData() {
    return quantity != null;
  }
}
