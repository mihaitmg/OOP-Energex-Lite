package opcom;

public final class GetErrorEvent extends OutputEvent {
  private final String from;
  private final String to;
  private final String message;

  public GetErrorEvent(final String timestamp,
                       final String from,
                       final String to) {
    super("get", timestamp, "ERROR");
    this.from = from;
    this.to = to;
    this.message = "Access denied: DAM_PRICE_PREDICTION requires PREMIUM subscription.";
  }

  public String getFrom() {
    return from;
  }

  public String getTo() {
    return to;
  }

  public String getMessage() {
    return message;
  }
}
