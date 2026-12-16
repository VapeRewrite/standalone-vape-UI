package gg.vape.ui.click.frame.impl.profile;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PublicProfileDateFormatUtil {
    private static final DateFormat DATE_TIME_FORMAT = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
    private static final DateFormat DATE_FORMAT = new SimpleDateFormat("MMM dd, yyyy");

    public static String formatDateTime(Date date) {
        return DATE_TIME_FORMAT.format(date);
    }

    @Deprecated
    public static String T(Date date) {
        return PublicProfileDateFormatUtil.formatDateTime(date);
    }

    public static String formatDate(Date date) {
        return DATE_FORMAT.format(date);
    }

    @Deprecated
    public static String H(Date date) {
        return PublicProfileDateFormatUtil.formatDate(date);
    }

    public static String formatRelativeTime(Date date) {
        long elapsedMillis = System.currentTimeMillis() - date.getTime();
        if (elapsedMillis < 1000L) {
            return "just now";
        }
        if (elapsedMillis < 60000L) {
            long elapsedSeconds = elapsedMillis / 1000L;
            return elapsedSeconds + " second" + (elapsedSeconds == 1L ? "" : "s") + " ago";
        }
        if (elapsedMillis < 3600000L) {
            long elapsedMinutes = elapsedMillis / 60000L;
            return elapsedMinutes + " minute" + (elapsedMinutes == 1L ? "" : "s") + " ago";
        }
        if (elapsedMillis < 86400000L) {
            long elapsedHours = elapsedMillis / 3600000L;
            return elapsedHours + " hour" + (elapsedHours == 1L ? "" : "s") + " ago";
        }
        long elapsedDays = elapsedMillis / 86400000L;
        return elapsedDays + " day" + (elapsedDays == 1L ? "" : "s") + " ago";
    }

    @Deprecated
    public static String i(Date date) {
        return PublicProfileDateFormatUtil.formatRelativeTime(date);
    }
}

