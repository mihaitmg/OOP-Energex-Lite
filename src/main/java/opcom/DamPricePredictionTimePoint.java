package opcom;

public class DamPricePredictionTimePoint extends MarketTimePoint {
    private Double predictedPriceEurMwh;
    private Double spikeProbability;

    public DamPricePredictionTimePoint(int intervalIndex, String interval,
                                       Double predictedPriceEurMwh, Double spikeProbability) {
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

    public void setPredictedPriceEurMwh(Double predictedPriceEurMwh) {
        this.predictedPriceEurMwh = predictedPriceEurMwh;
    }

    public void setSpikeProbability(Double spikeProbability) {
        this.spikeProbability = spikeProbability;
    }
}
