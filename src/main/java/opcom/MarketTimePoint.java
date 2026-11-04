package opcom;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class MarketTimePoint {
    private int intervalIndex;
    private String interval;

    public MarketTimePoint(int intervalIndex, String interval) {
        this.intervalIndex = intervalIndex;
        this.interval = interval;
    }

    public MarketTimePoint() {};

    public int getIntervalIndex() {
        return intervalIndex;
    }

    public String getInterval() {
        return interval;
    }

    public void setIntervalIndex(int intervalIndex) {
        this.intervalIndex = intervalIndex;
    }

    public void setInterval(String interval) {
        this.interval = interval;
    }
}