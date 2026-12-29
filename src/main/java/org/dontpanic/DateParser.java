package org.dontpanic;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateParser {

    public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    Date parse(String dateString) {
        try {
            return DATE_FORMAT.parse(dateString);
        } catch (Exception e) {
            // Ignore
            return null;
        }
    }
}
