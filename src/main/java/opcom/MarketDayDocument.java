package opcom;

import java.util.ArrayList;
import java.util.List;

public class MarketDayDocument<T extends MarketTimePoint> {
    private String biddingZoneDomain;
    private String periodStart;
    private String periodEnd;
    private String resolution;
    private String currencyUnit;
    private String priceMeasureUnit;
    private String quantityMeasureUnit;
    private List<T> points = new ArrayList<>();

    public String getBiddingZoneDomain() {
        return biddingZoneDomain;
    }

    public String getPeriodStart() {
        return periodStart;
    }

    public String getPeriodEnd() {
        return periodEnd;
    }

    public String getResolution() {
        return resolution;
    }

    public String getCurrencyUnit() {
        return currencyUnit;
    }

    public String getPriceMeasureUnit() {
        return priceMeasureUnit;
    }

    public String getQuantityMeasureUnit() {
        return quantityMeasureUnit;
    }

    public List<T> getPoints() {
        return points;
    }

    public void setBiddingZoneDomain(String biddingZoneDomain) {
        this.biddingZoneDomain = biddingZoneDomain;
    }

    public void setPeriodStart(String periodStart) {
        this.periodStart = periodStart;
    }

    public void setPeriodEnd(String periodEnd) {
        this.periodEnd = periodEnd;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public void setCurrencyUnit(String currencyUnit) {
        this.currencyUnit = currencyUnit;
    }

    public void setPriceMeasureUnit(String priceMeasureUnit) {
        this.priceMeasureUnit = priceMeasureUnit;
    }

    public void setQuantityMeasureUnit(String quantityMeasureUnit) {
        this.quantityMeasureUnit = quantityMeasureUnit;
    }

    public void setPoints(List<T> points) {
        this.points = points;
    }
}
