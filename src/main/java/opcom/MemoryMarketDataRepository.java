package opcom;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class MemoryMarketDataRepository implements MarketDataRepository {
  public static final int DATE_LENGTH = 10;
  private final Map<DataTypes, TreeMap<String, MarketDayDocument<?>>> storage;

  public MemoryMarketDataRepository() {
    storage = new EnumMap<>(DataTypes.class);
    for (final DataTypes type : DataTypes.values()) {
      storage.put(type, new TreeMap<>());
    }
  }

  private String extractDate(final String timestamp) {
    return timestamp.substring(0, DATE_LENGTH);
  }

  /**
   * @param type
   * @param periodStart
   * @param periodEnd
   * @return A list of market day documents according to 'type'
   */
  @Override
  public List<MarketDayDocument<?>> select(final DataTypes type, final String periodStart,
                                           final String periodEnd) {
    final String startDate = extractDate(periodStart);
    final String endDate = extractDate(periodEnd);

    final TreeMap<String, MarketDayDocument<?>> dayMapping = storage.get(type);
    if (startDate.equals(endDate)) {
      final MarketDayDocument<?> day = dayMapping.get(startDate);
      return day != null ? List.of(day) : List.of();
    }

    return new ArrayList<>(dayMapping.subMap(startDate, true,
            endDate, true).values());
  }

  /**
   * Inserts a pair made of the date key and the market document into the storage repository
   * @param type
   * @param periodStart
   * @param periodEnd
   * @param document
   */
  @Override
  public void insert(final DataTypes type, final String periodStart,
                     final String periodEnd, final MarketDayDocument<?> document) {
    final String dateKey = extractDate(periodStart);
    storage.get(type).put(dateKey, document);
  }

  /**
   * Updates a pair inside the repository entry and puts it back
   * @param type
   * @param periodStart
   * @param periodEnd
   * @param document
   */
  @Override
  public void update(final DataTypes type, final String periodStart,
                     final String periodEnd, final MarketDayDocument<?> document) {
    final String dateKey = extractDate(periodStart);
    storage.get(type).put(dateKey, document);
  }

  /**
   * @param type
   * @param date
   * @return The document according to the date 'date' and type 'type'
   */
  @Override
  public MarketDayDocument<?> getDayDocument(final DataTypes type, final String date) {
    return storage.get(type).get(extractDate(date));
  }

  /**
   * Clears the entire repository
   */
  @Override
  public void clear() {
    for (final TreeMap<String, MarketDayDocument<?>> dayMap : storage.values()) {
      dayMap.clear();
    }
  }
}
