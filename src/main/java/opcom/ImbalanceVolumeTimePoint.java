package opcom;

public class ImbalanceVolumeTimePoint extends MarketTimePoint {
    private Double positiveImbalanceVol;
    private Double negativeImbalanceVol;

    public ImbalanceVolumeTimePoint(int intervalIndex, String interval,
                                    Double positiveImbalanceVol, Double negativeImbalanceVol) {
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

    public void setPositiveImbalanceVol(Double positiveImbalanceVol) {
        this.positiveImbalanceVol = positiveImbalanceVol;
    }

    public void setNegativeImbalanceVol(Double negativeImbalanceVol) {
        this.negativeImbalanceVol = negativeImbalanceVol;
    }
}
