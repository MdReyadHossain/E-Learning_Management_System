package Utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CoreUtils {
    public static String getCurrentTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public static String formatDate(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd").format(date);
    }

    public static String hideString(String text) {
        if (text == null) return null;
        return "*".repeat(text.length());
    }
}
