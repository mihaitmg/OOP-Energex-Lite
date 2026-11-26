package opcom;

public final class GetWarningEvent extends OutputEvent {
  private final String from;
  private final String to;
  private final Object data;
  private final String message;

  public GetWarningEvent(final String timestamp,
                         final String from,
                         final String to) {
    super("get", timestamp, "WARNING");
    this.from = from;
    this.to = to;
    this.data = null;
    this.message = "Data is not yet available. Try again later.";
  }

  public String getFrom() {
    return from;
  }

  public String getTo() {
    return to;
  }

  public Object getData() {
    return data;
  }

  public String getMessage() {
    return message;
  }
}
