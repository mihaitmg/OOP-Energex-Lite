package opcom;

public final class DamPricePredictionTimePoint extends MarketTimePoint {
  private static final double MIN_PRICE = -500.0;
  private static final double MAX_PRICE = 4000.0;
  private static final double MIN_PROB = 0.0;
  private static final double MAX_PROB = 1.0;

  private Double predictedPriceEurMwh;
  private Double spikeProbability;

  public DamPricePredictionTimePoint(final int intervalIndex,
                                     final String interval,
                                     final Double predictedPriceEurMwh,
                                     final Double spikeProbability) {
    super(intervalIndex, interval);
    this.predictedPriceEurMwh = predictedPriceEurMwh;
    this.spikeProbability = spikeProbability;
  }

  public DamPricePredictionTimePoint() {
    super();
  }

  public Double getPredictedPriceEurMwh() {
    return predictedPriceEurMwh;
  }

  public Double getSpikeProbability() {
    return spikeProbability;
  }

  public void setPredictedPriceEurMwh(final Double predictedPriceEurMwh) {
    this.predictedPriceEurMwh = predictedPriceEurMwh;
  }

  public void setSpikeProbability(final Double spikeProbability) {
    this.spikeProbability = spikeProbability;
  }

  @Override
  public String validate(final Double previousValue) {
    if (predictedPriceEurMwh == null) {
      return "PredictedPriceEurMwh is null; interval skipped.";
    }
    if (predictedPriceEurMwh < MIN_PRICE || predictedPriceEurMwh > MAX_PRICE) {
      return "PredictedPriceEurMwh " + predictedPriceEurMwh
              + " is outside the market range [-500, 4000] EUR/MWh; interval skipped.";
    }
    if (spikeProbability == null) {
      return "SpikeProbability is null; interval skipped.";
    }
    if (spikeProbability < MIN_PROB || spikeProbability > MAX_PROB) {
      return "SpikeProbability " + spikeProbability
              + " is outside the valid range [0.0, 1.0]; interval skipped.";
    }
    return null;
  }

  @Override
  public boolean hasData() {
    return predictedPriceEurMwh != null && spikeProbability != null;
  }
}
