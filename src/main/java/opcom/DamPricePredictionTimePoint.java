package opcom;

public final class DamPricePredictionTimePoint extends MarketTimePoint {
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
}
