package opcom;

public final class DamPriceTimePoint extends MarketTimePoint {
  private static final double MIN_PRICE = -500.0;
  private static final double MAX_PRICE = 4000.0;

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

  @Override
  public String validate(final Double previousValue) {
    if (priceAmount == null) {
      return "PriceAmount is null; interval skipped.";
    }
    if (priceAmount < MIN_PRICE || priceAmount > MAX_PRICE) {
      return "PriceAmount " + priceAmount
              + " is outside the market range [-500, 4000] EUR/MWh; interval skipped.";
    }
    return null;
  }

  @Override
  public boolean hasData() {
    return priceAmount != null;
  }
}
