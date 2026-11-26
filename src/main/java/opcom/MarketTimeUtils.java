package opcom;

public final class MarketTimeUtils {
  private MarketTimeUtils() {
    throw new AssertionError("Util class! CANNOT be instantiated.");
  }

  public static final int HOURS_IN_A_DAY = 24;
  public static final int MINUTES_IN_AN_HOUR = 60;
  public static final int QUARTER_HOUR = 15;
  public static final int QUARTERS_IN_AN_HOUR = 4;
  public static final int LAST_INTERVAL_INDEX = 96;
  public static final int LAST_HOUR_OF_DAY = 23;

  /**
   * @param intervalIndex
   * @return A string in the format "HH:MM - HH:MM" being the corresponding interval
   * of the index 'intervalIndex'
   */
  public static String getInterval(final int intervalIndex) {
    int endHour = (intervalIndex / QUARTERS_IN_AN_HOUR);

    final int endMinute = QUARTER_HOUR * (intervalIndex % QUARTERS_IN_AN_HOUR);

    int startHour = endHour;
    int startMinute = endMinute - QUARTER_HOUR;

    if (startMinute < 0) {
      startMinute = MINUTES_IN_AN_HOUR - QUARTER_HOUR;
      startHour -= 1;
    }

    endHour %= HOURS_IN_A_DAY;

    return String.format("%02d:%02d - %02d:%02d",
            startHour, startMinute, endHour, endMinute);
  }

  /**
   * @param interval
   * @return The index of the interval string given as "HH:MM-HH:MM"
   */
  public static int getIntervalIndex(final String interval) {
    final String[] times = interval.replace(" ", "").split("-");
    final String[] startTime = times[0].split(":");
    final String[] endTime = times[1].split(":");

    final int startHour = Integer.parseInt(startTime[0]);
    final int startMinute = Integer.parseInt(startTime[1]);

    final int endHour = Integer.parseInt(endTime[0]);
    final int endMinute = Integer.parseInt(endTime[1]);

    switch (Math.abs(endHour - startHour)) {
      case 0 -> {
        return (endHour * QUARTERS_IN_AN_HOUR) + (endMinute / QUARTER_HOUR);
      }
      case 1 -> {
        return (endHour * QUARTERS_IN_AN_HOUR);
      }
      case LAST_HOUR_OF_DAY -> {
        return LAST_INTERVAL_INDEX;
      }
      default -> {
        return -1;
      }
    }
  }
}
