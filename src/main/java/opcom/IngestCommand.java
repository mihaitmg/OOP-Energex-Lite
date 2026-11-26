package opcom;

import fileio.CommandInput;
import fileio.CommandParametersInput;
import fileio.MarketDataInput;
import java.util.List;

public final class IngestCommand implements MarketCommand {
  private static final int DATE_LENGTH = 10;

  private final String commandName;
  private final MarketDataRepository repository;
  private final TemplateLoader templateLoader;

  public IngestCommand(final String commandName,
                       final MarketDataRepository repository,
                       final TemplateLoader templateLoader) {
    this.commandName = commandName;
    this.repository = repository;
    this.templateLoader = templateLoader;
  }

  @Override
  public void execute(final CommandInput cmd, final List<OutputEvent> events) {
    final CommandParametersInput params = cmd.getParameters();
    if (params == null || params.getData() == null) {
      return;
    }

    for (final MarketDataInput entry : params.getData()) {
      final String rawId = entry.id() != null ? entry.id() : params.getDataType();
      final DataTypes type = parseDataType(rawId);
      if (type == null) {
        continue;
      }

      final int intervalIndex = MarketTimeUtils.getIntervalIndex(entry.interval());
      final String formattedInterval = MarketTimeUtils.getInterval(intervalIndex);
      final MarketTimePoint point = createTimePoint(type, intervalIndex, formattedInterval, entry);

      Double prevValue = null;
      if (type == DataTypes.GRID_LOAD) {
        prevValue = findPreviousGridLoad(entry.date(), intervalIndex);
      }

      final String warningMsg = point.validate(prevValue);
      if (warningMsg != null) {
        if ("import".equals(commandName)) {
          clearSlot(type, entry.date(), intervalIndex);
        }
        events.add(new IngestWarningEvent(
                commandName, cmd.getTimestamp(), type.name(),
                entry.date(), formattedInterval, intervalIndex, warningMsg));
        continue;
      }

      savePoint(type, entry.date(), point);
    }
  }

  private Double findPreviousGridLoad(final String date, final int currentIndex) {
    final List<MarketDayDocument<?>> docs = repository.select(
            DataTypes.GRID_LOAD, "0000-01-01", date);
    Double lastValid = null;

    for (final MarketDayDocument<?> doc : docs) {
      if (doc == null) {
        continue;
      }
      final String docDate = doc.getPeriodStart().substring(0, DATE_LENGTH);
      for (final MarketTimePoint pt : doc.getPoints()) {
        if (!pt.hasData()) {
          continue;
        }
        if (docDate.compareTo(date) < 0
                || (docDate.equals(date) && pt.getIntervalIndex() < currentIndex)) {
          if (pt instanceof final GridLoadTimePoint glPt) {
            lastValid = glPt.getQuantity();
          }
        }
      }
    }
    return lastValid;
  }

  private MarketTimePoint createTimePoint(final DataTypes type, final int index,
                                          final String interval, final MarketDataInput entry) {
    final Double qty = entry.quantity() != null ? entry.quantity().doubleValue() : null;
    return switch (type) {
      case DAM_PRICE -> new DamPriceTimePoint(index, interval, entry.priceAmount());
      case DAM_PRICE_PREDICTION -> new DamPricePredictionTimePoint(
              index, interval, entry.predictedPriceEurMwh(), entry.spikeProbability());
      case GRID_LOAD -> new GridLoadTimePoint(index, interval, qty, entry.reservesRequiredMW());
      case GRID_LOAD_PREDICTION ->
              new GridLoadPredictionTimePoint(index, interval, qty, entry.reservesRequiredMW());
      case IMBALANCE_PRICE -> new ImbalancePriceTimePoint(
              index, interval, entry.positiveImbalancePrice(), entry.negativeImbalancePrice());
      case IMBALANCE_VOLUME -> new ImbalanceVolumeTimePoint(
              index, interval, entry.positiveImbalanceVol(), entry.negativeImbalanceVol());
    };
  }

  @SuppressWarnings({ "unchecked", "rawtypes" })
  private void savePoint(final DataTypes type, final String date, final MarketTimePoint point) {
    MarketDayDocument doc = repository.getDayDocument(type, date);
    if (doc == null) {
      doc = templateLoader.loadDayDocument(type, date);
      doc.getPoints().set(point.getIntervalIndex() - 1, point);
      repository.insert(type, doc.getPeriodStart(), doc.getPeriodEnd(), doc);
    } else {
      doc.getPoints().set(point.getIntervalIndex() - 1, point);
      repository.update(type, doc.getPeriodStart(), doc.getPeriodEnd(), doc);
    }
  }

  @SuppressWarnings({ "unchecked", "rawtypes" })
  private void clearSlot(final DataTypes type, final String date, final int intervalIndex) {
    final MarketDayDocument doc = repository.getDayDocument(type, date);
    if (doc != null) {
      final MarketTimePoint empty = templateLoader.createEmptyPoint(type, intervalIndex);
      doc.getPoints().set(intervalIndex - 1, empty);
      repository.update(type, doc.getPeriodStart(), doc.getPeriodEnd(), doc);
    }
  }

  private DataTypes parseDataType(final String raw) {
    if (raw == null) {
      return null;
    }
    try {
      return DataTypes.valueOf(raw);
    } catch (final IllegalArgumentException e) {
      return null;
    }
  }
}
