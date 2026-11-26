package opcom;

public abstract class OutputEvent {
  private final String command;
  private final String timestamp;
  private final String status;

  protected OutputEvent(final String command, final String timestamp, final String status) {
    this.command = command;
    this.timestamp = timestamp;
    this.status = status;
  }

  public final String getCommand() {
    return command;
  }

  public final String getTimestamp() {
    return timestamp;
  }

  public final String getStatus() {
    return status;
  }
}
