package opcom;

public final class DamPriceTimePoint extends MarketTimePoint {
  private Double priceAmount;

  public DamPriceTimePoint(final int intervalIndex, final String interval,
                           final Double priceAmount) {
    super(intervalIndex, interval);
    this.priceAmount = priceAmount;
  }

  public DamPriceTimePoint() {
    super();
  }

  public Double getPriceAmount() {
    return priceAmount;
  }

  public void setPriceAmount(final Double priceAmount) {
    this.priceAmount = priceAmount;
  }
}
