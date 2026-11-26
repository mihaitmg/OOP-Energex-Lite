package opcom;

public final class IngestWarningEvent extends OutputEvent {
  private final String id;
  private final String date;
  private final String interval;
  private final int intervalIndex;
  private final String message;

  public IngestWarningEvent(final String command,
                            final String timestamp,
                            final String id,
                            final String date,
                            final String interval,
                            final int intervalIndex,
                            final String message) {
    super(command, timestamp, "WARNING");
    this.id = id;
    this.date = date;
    this.interval = interval;
    this.intervalIndex = intervalIndex;
    this.message = message;
  }

  public String getId() {
    return id;
  }

  public String getDate() {
    return date;
  }

  public String getInterval() {
    return interval;
  }

  public int getIntervalIndex() {
    return intervalIndex;
  }

  public String getMessage() {
    return message;
  }
}
