package opcom;

public final class ImbalanceVolumeTimePoint extends MarketTimePoint {
  private Double positiveImbalanceVol;
  private Double negativeImbalanceVol;

  public ImbalanceVolumeTimePoint(final int intervalIndex, final String interval,
                                  final Double positiveImbalanceVol,
                                  final Double negativeImbalanceVol) {
    super(intervalIndex, interval);
    this.positiveImbalanceVol = positiveImbalanceVol;
    this.negativeImbalanceVol = negativeImbalanceVol;
  }

  public ImbalanceVolumeTimePoint() {
    super();
  }

  public Double getPositiveImbalanceVol() {
    return positiveImbalanceVol;
  }

  public Double getNegativeImbalanceVol() {
    return negativeImbalanceVol;
  }

  public void setPositiveImbalanceVol(final Double positiveImbalanceVol) {
    this.positiveImbalanceVol = positiveImbalanceVol;
  }

  public void setNegativeImbalanceVol(final Double negativeImbalanceVol) {
    this.negativeImbalanceVol = negativeImbalanceVol;
  }
}
