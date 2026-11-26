package opcom;

import java.util.List;

public record DayDataOutput(String id, String date, List<MarketTimePoint> data) {

}
