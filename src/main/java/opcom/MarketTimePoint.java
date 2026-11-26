package opcom;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class MarketTimePoint {
  private String interval;
  private int intervalIndex;

  public MarketTimePoint(final int intervalIndex, final String interval) {
    this.intervalIndex = intervalIndex;
    this.interval = interval;
  }

  public MarketTimePoint() {
  }

  public final int getIntervalIndex() {
    return intervalIndex;
  }

  public final String getInterval() {
    return interval;
  }

  public final void setIntervalIndex(final int intervalIndex) {
    this.intervalIndex = intervalIndex;
  }

  public final void setInterval(final String interval) {
    this.interval = interval;
  }

  /**
   * Validates the current time point against the market business logic
   * @param previousValue prev valid value
   * @return null if valid, or an appropirate warning message
   */
  public abstract String validate(Double previousValue);

  /**
   * Checks if this time point contains actual populated data
   * @return true if populated and false otherwise
   */
  public abstract boolean hasData();
}
