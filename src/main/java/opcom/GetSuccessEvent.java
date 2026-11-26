package opcom;

import java.util.List;

public final class GetSuccessEvent extends OutputEvent {
  private final String from;
  private final String to;
  private final List<DayDataOutput> data;

  public GetSuccessEvent(final String timestamp,
                         final String from,
                         final String to,
                         final List<DayDataOutput> data) {
    super("get", timestamp, "SUCCESS");
    this.from = from;
    this.to = to;
    this.data = data;
  }

  public String getFrom() {
    return from;
  }

  public String getTo() {
    return to;
  }

  public List<DayDataOutput> getData() {
    return data;
  }
}
