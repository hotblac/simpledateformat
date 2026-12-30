package org.dontpanic;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateParser {

    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT = ThreadLocal.withInitial(() -> new SimpleDateFormat("dd/MM/yyyy"));

    Date parse(String dateString) {
        try {
            return DATE_FORMAT.get().parse(dateString);
        } catch (Exception e) {
            // Ignore
            return null;
        }
    }
}
