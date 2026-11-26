package opcom;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;

public final class TemplateLoader {
  private static final String TEMPLATE_DIR = "template";

  private final ObjectMapper mapper;

  public TemplateLoader(final ObjectMapper mapper) {
    this.mapper = mapper;
  }

  /**
   * Loads a daily document template for the given data type and sets its date
   * @param type the market data type
   * @param date the target date
   * @return the initialized market day document
   */
  public MarketDayDocument<?> loadDayDocument(final DataTypes type, final String date) {
    final File templateFile = new File(TEMPLATE_DIR, getTemplateFileName(type));
    try {
      final JavaType docType = mapper.getTypeFactory()
              .constructParametricType(MarketDayDocument.class, getPointClass(type));
      final MarketDayDocument<?> doc = mapper.readValue(templateFile, docType);
      doc.setPeriodStart(date + "T00:00");
      doc.setPeriodEnd(date + "T24:00");
      return doc;
    } catch (final IOException e) {
      throw new UncheckedIOException("Failed to load template: " + templateFile.getPath(), e);
    }
  }

  /**
   * Creates an empty time point for a given data type and interval index
   * @param type          the market data type
   * @param intervalIndex the interval index (1..=96)
   * @return an empty market time point instance
   */
  public MarketTimePoint createEmptyPoint(final DataTypes type, final int intervalIndex) {
    final String interval = MarketTimeUtils.getInterval(intervalIndex);
    return switch (type) {
      case DAM_PRICE -> new DamPriceTimePoint(intervalIndex, interval, null);
      case DAM_PRICE_PREDICTION ->
              new DamPricePredictionTimePoint(intervalIndex, interval, null, null);
      case GRID_LOAD -> new GridLoadTimePoint(intervalIndex, interval, null, null);
      case GRID_LOAD_PREDICTION ->
              new GridLoadPredictionTimePoint(intervalIndex, interval, null, null);
      case IMBALANCE_PRICE -> new ImbalancePriceTimePoint(intervalIndex, interval, null, null);
      case IMBALANCE_VOLUME -> new ImbalanceVolumeTimePoint(intervalIndex, interval, null, null);
    };
  }

  private String getTemplateFileName(final DataTypes type) {
    return switch (type) {
      case DAM_PRICE -> "dam_prices.json";
      case DAM_PRICE_PREDICTION -> "dam_prices_prediction.json";
      case GRID_LOAD -> "grid_load.json";
      case GRID_LOAD_PREDICTION -> "grid_load_prediction.json";
      case IMBALANCE_PRICE -> "imbalance_prices.json";
      case IMBALANCE_VOLUME -> "imbalance_volumes.json";
    };
  }

  private Class<? extends MarketTimePoint> getPointClass(final DataTypes type) {
    return switch (type) {
      case DAM_PRICE -> DamPriceTimePoint.class;
      case DAM_PRICE_PREDICTION -> DamPricePredictionTimePoint.class;
      case GRID_LOAD -> GridLoadTimePoint.class;
      case GRID_LOAD_PREDICTION -> GridLoadPredictionTimePoint.class;
      case IMBALANCE_PRICE -> ImbalancePriceTimePoint.class;
      case IMBALANCE_VOLUME -> ImbalanceVolumeTimePoint.class;
    };
  }
}
