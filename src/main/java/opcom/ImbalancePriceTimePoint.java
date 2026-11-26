package opcom;

public final class ImbalancePriceTimePoint extends MarketTimePoint {
  private static final double MAX_ABS_PRICE = 15000.0;

  private Double positiveImbalancePrice;
  private Double negativeImbalancePrice;

  public ImbalancePriceTimePoint(final int intervalIndex,
                                 final String interval,
                                 final Double positiveImbalancePrice,
                                 final Double negativeImbalancePrice) {
    super(intervalIndex, interval);
    this.positiveImbalancePrice = positiveImbalancePrice;
    this.negativeImbalancePrice = negativeImbalancePrice;
  }

  public ImbalancePriceTimePoint() {
    super();
  }

  public Double getPositiveImbalancePrice() {
    return positiveImbalancePrice;
  }

  public Double getNegativeImbalancePrice() {
    return negativeImbalancePrice;
  }

  public void setPositiveImbalancePrice(final Double positiveImbalancePrice) {
    this.positiveImbalancePrice = positiveImbalancePrice;
  }

  public void setNegativeImbalancePrice(final Double negativeImbalancePrice) {
    this.negativeImbalancePrice = negativeImbalancePrice;
  }

  @Override
  public String validate(final Double previousValue) {
    if (positiveImbalancePrice == null) {
      return "PositiveImbalancePrice is null; interval skipped.";
    }
    if (Math.abs(positiveImbalancePrice) > MAX_ABS_PRICE) {
      return "PositiveImbalancePrice " + positiveImbalancePrice
              + " exceeds the maximum allowed value 15000 EUR/MWh; interval skipped.";
    }
    if (negativeImbalancePrice == null) {
      return "NegativeImbalancePrice is null; interval skipped.";
    }
    if (Math.abs(negativeImbalancePrice) > MAX_ABS_PRICE) {
      return "NegativeImbalancePrice " + negativeImbalancePrice
              + " exceeds the maximum allowed value 15000 EUR/MWh; interval skipped.";
    }
    return null;
  }

  @Override
  public boolean hasData() {
    return positiveImbalancePrice != null && negativeImbalancePrice != null;
  }
}
