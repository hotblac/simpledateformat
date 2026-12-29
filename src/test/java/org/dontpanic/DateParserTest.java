package org.dontpanic;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class DateParserTest {

    @Test
    void testParse() throws Exception {
        Date expected = new GregorianCalendar(2026, Calendar.JANUARY, 25).getTime();
        DateParser parser = new DateParser();
        assertEquals(expected, parser.parse("25/01/2026"));
    }

    @Test
    void testParallelCallsToParse() {
        Date expected = new GregorianCalendar(2026, Calendar.JANUARY, 25).getTime();
        DateParser parser = new DateParser();
        Set<Date> results = IntStream.range(0, 1000)
                .parallel()
                .mapToObj(_ -> parser.parse("25/01/2026"))
                .collect(Collectors.toSet());

        // We've parsed the same date repeatedly. Expect exactly one unique date.
        assertEquals( 1, results.size(),
                () -> "Multiple dates parsed from the same string: " + System.lineSeparator() + uniqueDates(results, 10));
        assertEquals(expected, results.iterator().next());
    }

    @Test
    void testMultipleInstancesOfDateParser() {
        Date expected = new GregorianCalendar(2026, Calendar.JANUARY, 25).getTime();
        Set<Date> results = IntStream.range(0, 1000)
                .parallel()
                .mapToObj(_ -> new DateParser().parse("25/01/2026"))
                .collect(Collectors.toSet());

        // We've parsed the same date repeatedly. Expect exactly one unique date.
        assertEquals( 1, results.size(),
                () -> "Multiple dates parsed from the same string: " + System.lineSeparator() + uniqueDates(results, 10));
        assertEquals(expected, results.iterator().next());
    }

    /**
     * Join the first n unique dates as a string
     */
    private String uniqueDates(Collection<Date> dates, int n) {
        return dates.stream().distinct().limit(n)
                .map(d -> Objects.nonNull(d) ? d.toString() : "null")
                .collect(Collectors.joining(System.lineSeparator()));
    }
}