package opcom;

public class ImbalancePriceTimePoint extends MarketTimePoint {
    private Double positiveImbalancePrice;
    private Double negativeImbalancePrice;

    public ImbalancePriceTimePoint(int intervalIndex, String interval,
                                   Double positiveImbalancePrice, Double negativeImbalancePrice) {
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

    public void setPositiveImbalancePrice(Double positiveImbalancePrice) {
        this.positiveImbalancePrice = positiveImbalancePrice;
    }

    public void setNegativeImbalancePrice(Double negativeImbalancePrice) {
        this.negativeImbalancePrice = negativeImbalancePrice;
    }
}
