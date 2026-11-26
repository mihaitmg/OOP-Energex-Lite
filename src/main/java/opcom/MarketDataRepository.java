package opcom;

import java.util.List;

public interface MarketDataRepository {

  /**
   * The select prototype for the market repository
   * @param type
   * @param periodStart
   * @param periodEnd
   * @return a list of the market day document appropriate to the specified type and periods
   */
  List<MarketDayDocument<?>>
  select(DataTypes type, String periodStart, String periodEnd);

  /**
   * Inserts the data of the market document into the repository
   * @param type
   * @param periodStart
   * @param periodEnd
   * @param document
   */
  void insert(DataTypes type, String periodStart, String periodEnd,
              MarketDayDocument<?> document);

  /**
   * Updates an entry inside the market data repository and re-inserts it
   * @param type
   * @param periodStart
   * @param periodEnd
   * @param document
   */
  void update(DataTypes type, String periodStart, String periodEnd,
              MarketDayDocument<?> document);

  /**
   * @param type
   * @param date
   * @return The day document according to the type 'type' at the given date 'date'
   */
  MarketDayDocument<?> getDayDocument(DataTypes type, String date);

  /**
   * Clears the storage values of the repository
   */
  void clear();
}
