package opcom;

import fileio.CommandInput;
import fileio.CommandParametersInput;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class GetCommand implements MarketCommand {
  private static final int DATE_LENGTH = 10;
  private static final int TIME_START = 11;
  private static final int TIME_END = 16;

  private final MarketDataRepository repository;

  public GetCommand(final MarketDataRepository repository) {
    this.repository = repository;
  }

  @Override
  public void execute(final CommandInput cmd, final List<OutputEvent> events) {
    final CommandParametersInput params = cmd.getParameters();
    if (params == null) {
      return;
    }

    final DataTypes type = parseDataType(params.getDataType());
    if (type == null) {
      return;
    }

    final boolean unauthorized = "FREE".equals(params.getClientTier())
            && type == DataTypes.DAM_PRICE_PREDICTION;

    if (params.getTarget() != null) {
      handleTarget(cmd, type, params.getTarget(), unauthorized, events);
    } else if (params.getStart() != null && params.getEnd() != null) {
      handleRange(cmd, type, params.getStart(), params.getEnd(), unauthorized, events);
    }
  }

  private void handleTarget(final CommandInput cmd, final DataTypes type,
                            final String target, final boolean unauthorized,
                            final List<OutputEvent> events) {
    if ("LATEST".equals(target)) {
      handleLatest(cmd, type, unauthorized, events);
      return;
    }

    final String date = target.substring(0, DATE_LENGTH);
    final String startHHMM = target.substring(TIME_START, TIME_END);
    final String endTimestamp = add15Minutes(target);
    final String endHHMM = endTimestamp.substring(TIME_START, TIME_END);

    if (unauthorized) {
      events.add(new GetErrorEvent(cmd.getTimestamp(), target, endTimestamp));
      return;
    }

    final int targetIndex = MarketTimeUtils.getIntervalIndex(startHHMM + "-" + endHHMM);
    final MarketDayDocument<?> doc = repository.getDayDocument(type, date);

    MarketTimePoint found = null;
    if (doc != null) {
      final MarketTimePoint candidate = doc.getPoints().get(targetIndex - 1);
      if (candidate.hasData()) {
        found = candidate;
      }
    }

    if (found == null) {
      events.add(new GetWarningEvent(cmd.getTimestamp(), target, endTimestamp));
      return;
    }

    final DayDataOutput dayOut = new DayDataOutput(type.name(), date, List.of(found));
    events.add(new GetSuccessEvent(cmd.getTimestamp(), target, endTimestamp, List.of(dayOut)));
  }

  private void handleLatest(final CommandInput cmd, final DataTypes type,
                            final boolean unauthorized, final List<OutputEvent> events) {
    final List<MarketDayDocument<?>> docs = repository.select(type, "0067-67-67", "6767-67-67");
    String latestDate = null;
    MarketTimePoint latestPoint = null;

    for (final MarketDayDocument<?> doc : docs) {
      if (doc == null) {
        continue;
      }
      final String docDate = doc.getPeriodStart().substring(0, DATE_LENGTH);
      for (final MarketTimePoint pt : doc.getPoints()) {
        if (pt.hasData()) {
          latestDate = docDate;
          latestPoint = pt;
        }
      }
    }

    if (latestPoint == null) {
      final String fromTs = cmd.getTimestamp();
      final String toTs = add15Minutes(fromTs);
      if (unauthorized) {
        events.add(new GetErrorEvent(cmd.getTimestamp(), fromTs, toTs));
      } else {
        events.add(new GetWarningEvent(cmd.getTimestamp(), fromTs, toTs));
      }
      return;
    }

    final String[] parts = latestPoint.getInterval().split(" - ");
    final String fromTs = latestDate + "T" + parts[0];
    final String toTs = add15Minutes(fromTs);

    if (unauthorized) {
      events.add(new GetErrorEvent(cmd.getTimestamp(), fromTs, toTs));
      return;
    }

    final DayDataOutput dayOut = new DayDataOutput(type.name(), latestDate, List.of(latestPoint));
    events.add(new GetSuccessEvent(cmd.getTimestamp(), fromTs, toTs, List.of(dayOut)));
  }

  private void handleRange(final CommandInput cmd, final DataTypes type,
                           final String start, final String end,
                           final boolean unauthorized, final List<OutputEvent> events) {
    if (unauthorized) {
      events.add(new GetErrorEvent(cmd.getTimestamp(), start, end));
      return;
    }

    final List<MarketDayDocument<?>> docs = repository.select(type, start, end);
    final String startDate = start.substring(0, DATE_LENGTH);
    final String endDate = end.substring(0, DATE_LENGTH);
    final String startHHMM = start.substring(TIME_START, TIME_END);
    final String endHHMM = end.substring(TIME_START, TIME_END);

    final int startIdx = startQuarterIndex(startHHMM);
    final int endIdx = endQuarterIndex(endHHMM);

    final List<DayDataOutput> resultDays = new ArrayList<>();

    for (final MarketDayDocument<?> doc : docs) {
      if (doc == null) {
        continue;
      }
      final String docDate = doc.getPeriodStart().substring(0, DATE_LENGTH);
      if (docDate.equals(endDate) && !startDate.equals(endDate) && endHHMM.equals("00:00")) {
        continue;
      }

      final List<MarketTimePoint> filtered = new ArrayList<>();
      for (final MarketTimePoint pt : doc.getPoints()) {
        if (!pt.hasData()) {
          continue;
        }
        final int idx = pt.getIntervalIndex();
        final boolean afterStart = !docDate.equals(startDate) || idx >= startIdx;
        final boolean beforeEnd = !docDate.equals(endDate) || idx <= endIdx;
        if (afterStart && beforeEnd) {
          filtered.add(pt);
        }
      }

      if (!filtered.isEmpty()) {
        resultDays.add(new DayDataOutput(type.name(), docDate, filtered));
      }
    }

    if (resultDays.isEmpty()) {
      events.add(new GetWarningEvent(cmd.getTimestamp(), start, end));
      return;
    }

    events.add(new GetSuccessEvent(cmd.getTimestamp(), start, end, resultDays));
  }

  private int startQuarterIndex(final String hhmm) {
    final String[] parts = hhmm.split(":");
    final int h = Integer.parseInt(parts[0]);
    final int m = Integer.parseInt(parts[1]);
    return (h * MarketTimeUtils.QUARTERS_IN_AN_HOUR)
            + (m / MarketTimeUtils.QUARTER_HOUR) + 1;
  }

  private int endQuarterIndex(final String hhmm) {
    if (hhmm.equals("00:00") || hhmm.equals("24:00")) {
      return MarketTimeUtils.LAST_INTERVAL_INDEX;
    }
    final String[] parts = hhmm.split(":");
    final int h = Integer.parseInt(parts[0]);
    final int m = Integer.parseInt(parts[1]);
    return (h * MarketTimeUtils.QUARTERS_IN_AN_HOUR)
            + (m / MarketTimeUtils.QUARTER_HOUR);
  }

  private String add15Minutes(final String timestamp) {
    String date = timestamp.substring(0, DATE_LENGTH);
    final String[] hm = timestamp.substring(TIME_START, TIME_END).split(":");
    int h = Integer.parseInt(hm[0]);
    int m = Integer.parseInt(hm[1]) + MarketTimeUtils.QUARTER_HOUR;

    if (m >= MarketTimeUtils.MINUTES_IN_AN_HOUR) {
      m -= MarketTimeUtils.MINUTES_IN_AN_HOUR;
      h += 1;
    }
    if (h == MarketTimeUtils.HOURS_IN_A_DAY) {
      h = 0;
      date = LocalDate.parse(date).plusDays(1).toString();
    }
    return String.format("%sT%02d:%02d", date, h, m);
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
