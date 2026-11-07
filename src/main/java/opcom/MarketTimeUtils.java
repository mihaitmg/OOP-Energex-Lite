package opcom;

public final class MarketTimeUtils {
    private MarketTimeUtils() {
        throw new AssertionError("Util class! CANNOT be instantiated.");
    }

    public static String getInterval(int intervalIndex) {
        int endHour = (intervalIndex >> 2);

        int endMinute = 15 * (intervalIndex & 3);

        int startHour = endHour;
        int startMinute = endMinute - 15;

        if (startMinute < 0) {
            startMinute = 45;
            startHour -= 1;
        }

        endHour %= 24;

        return String.format("%02d:%02d - %02d:%02d",
                            startHour, startMinute, endHour, endMinute);
    }

    public static int getIntervalIndex(String interval) {
        String[] times = interval.replace(" ", "").split("-");
        String[] startTime = times[0].split(":");
        String[] endTime = times[1].split(":");

        int startHour = Integer.parseInt(startTime[0]);
        int startMinute = Integer.parseInt(startTime[1]);

        int endHour = Integer.parseInt(endTime[0]);
        int endMinute = Integer.parseInt(endTime[1]);

        switch(Math.abs(endHour - startHour)) {
            case 0 -> {
                return (endHour << 2) + (endMinute / 15);
            }
            case 1 -> {
                return (endHour << 2);
            }
            case 23 -> {
                return 96;
            }
            default -> {
                return -1; // this SHOULD not happen
            }
        }
    }
}