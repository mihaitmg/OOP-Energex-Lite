package opcom;

public class DamPriceTimePoint extends MarketTimePoint {
    private Double priceAmount;

    public DamPriceTimePoint(int intervalIndex, String interval, Double priceAmount) {
        super(intervalIndex, interval);
        this.priceAmount = priceAmount;
    }

    public DamPriceTimePoint() {
        super();
    };

    public Double getPriceAmount() {
        return priceAmount;
    }

    public void setPriceAmount(Double priceAmount) {
        this.priceAmount = priceAmount;
    }
}