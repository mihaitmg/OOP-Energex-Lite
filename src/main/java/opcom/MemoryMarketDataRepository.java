package opcom;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MemoryMarketDataRepository implements MarketDataRepository {
    private final Map<DataTypes, TreeMap<String, MarketDayDocument<?>>> storage;

    public MemoryMarketDataRepository() {
        storage = new EnumMap<>(DataTypes.class);
        for (DataTypes type : DataTypes.values()) {
            storage.put(type, new TreeMap<>());
        }
    }

    private String extractDate(String timestamp) {
        return timestamp.substring(0, 10);
    }

    public List<MarketDayDocument<?>> select(DataTypes type, String periodStart,
                                             String periodEnd) {
        String startDate = extractDate(periodStart);
        String endDate = extractDate(periodEnd);

        TreeMap<String, MarketDayDocument<?>> dayMapping = storage.get(type);
        if (startDate.equals(endDate)) {
            MarketDayDocument<?> day = dayMapping.get(startDate);
            return day != null ? List.of(day) : List.of();
        }

        return new ArrayList<>(dayMapping.subMap(startDate, true,
                                                 endDate, true).values());
    }

    public void insert(DataTypes type, String periodStart,
                       String periodEnd, MarketDayDocument<?> document) {
        String dateKey = extractDate(periodStart);
        storage.get(type).put(dateKey, document);
    }

    public void update(DataTypes type, String periodStart,
                       String periodEnd, MarketDayDocument<?> document) {
        String dateKey = extractDate(periodStart);
        storage.get(type).put(dateKey, document);
    }

    public MarketDayDocument<?> getDayDocument(DataTypes type, String date) {
        return storage.get(type).get(extractDate(date));
    }

    public void clear() {
        for (TreeMap<String, MarketDayDocument<?>> dayMap : storage.values()) {
            dayMap.clear();
        }
    }
}
