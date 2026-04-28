import java.time.*;
import java.time.format.DateTimeFormatter;

class DateTimeUtil {
    String date;
    String time;
    String dateTime;
    String format;
    String timezone;
    boolean is24Hour;
    String locale;

    static String now() {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }
}