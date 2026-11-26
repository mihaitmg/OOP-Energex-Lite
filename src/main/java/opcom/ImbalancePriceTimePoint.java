package opcom;

public final class ImbalancePriceTimePoint extends MarketTimePoint {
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
}
