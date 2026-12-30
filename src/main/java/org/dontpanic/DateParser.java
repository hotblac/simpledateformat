package org.dontpanic;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateParser {

    public static final String DATE_FORMAT = "dd/MM/yyyy";

    Date parse(String dateString) {
        try {
            return new SimpleDateFormat(DATE_FORMAT).parse(dateString);
        } catch (Exception e) {
            // Ignore
            return null;
        }
    }
}
