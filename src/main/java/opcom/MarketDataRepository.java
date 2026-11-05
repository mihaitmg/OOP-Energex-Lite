package opcom;

import java.util.List;

public interface MarketDataRepository {
    List<MarketDayDocument<?>>
    select(DataTypes type, String periodStart, String periodEnd);

    void insert(DataTypes type, String periodStart, String periodEnd,
                MarketDayDocument<?> document);

    void update(DataTypes type, String periodStart, String periodEnd,
                MarketDayDocument<?> document);

    MarketDayDocument<?> getDayDocument(DataTypes type, String data);

    void clear();
}
