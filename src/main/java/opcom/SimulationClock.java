package opcom;

import javax.management.BadAttributeValueExpException;
import java.time.Duration;
import java.time.LocalDateTime;

public final class SimulationClock {
  private LocalDateTime currentTime;
  private boolean importActive;
  private long totalTicks;

  public SimulationClock() {
    this.currentTime = null;
    this.importActive = false;
    this.totalTicks = 0;
  }

  /**
   * Moves the internal clock to the given timestamp
   *
   * @param timestamp
   */
  public void advanceTo(final String timestamp) {
    if (timestamp == null) {
      return;
    }
    final LocalDateTime nextTime = LocalDateTime.parse(timestamp);
    if (currentTime != null && nextTime.isAfter(currentTime)) {
      totalTicks += Duration.between(currentTime, nextTime).toMinutes();
    }
    currentTime = nextTime;
  }

  /**
   * Starts the data ingestion at 'timestamp'
   *
   * @param timestamp
   */
  public void startImport(final String timestamp) {
    advanceTo(timestamp);
    importActive = true;
  }

  /**
   * Stops data ingestion at 'timestamp'
   *
   * @param timestamp
   */
  public void stopImport(final String timestamp) {
    advanceTo(timestamp);
    importActive = false;
  }

  public boolean isImportActive() {
    return importActive;
  }

  public LocalDateTime getCurrentTime() {
    return currentTime;
  }

  public long getTotalTicks() {
    return totalTicks;
  }
}
