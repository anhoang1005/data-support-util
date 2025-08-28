package io.github.anhoang1005.interfaces.impl;

import io.github.anhoang1005.interfaces.DataDetector;
import io.github.anhoang1005.utils.Constants;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.List;

public class IDataDetector implements DataDetector {

    @Override
    public long parseDateTimeToTimestamp(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }
        input = input.trim().replace("-", "/");

        List<String> candidatePatterns = new ArrayList<>();

        // --- detect input ---
        if (Constants.ISO_REGEX.matcher(input).matches()) candidatePatterns.addAll(Constants.ISO_PATTERNS);
        else if (Constants.DATETIME_REGEX.matcher(input).matches()) candidatePatterns.addAll(Constants.DATETIME_PATTERNS);
        else if (Constants.DATE_REGEX.matcher(input).matches()) candidatePatterns.addAll(Constants.DATE_PATTERNS);
        else if (Constants.MONTH_YEAR_REGEX.matcher(input).matches()) candidatePatterns.addAll(Constants.MONTH_YEAR_PATTERNS);
        else if (Constants.YEAR_REGEX.matcher(input).matches()) candidatePatterns.addAll(Constants.YEAR_PATTERNS);

        if (candidatePatterns.isEmpty()) {
            throw new IllegalArgumentException("Cannot detect date format: " + input);
        }
        System.out.println(candidatePatterns.toString());

        for (String pattern : candidatePatterns) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern).withZone(ZoneId.systemDefault());
                TemporalAccessor accessor = formatter.parse(input);

                int year = accessor.isSupported(ChronoField.YEAR) ? accessor.get(ChronoField.YEAR) : 1970;
                int month = accessor.isSupported(ChronoField.MONTH_OF_YEAR) ? accessor.get(ChronoField.MONTH_OF_YEAR) : 1;
                int day = accessor.isSupported(ChronoField.DAY_OF_MONTH) ? accessor.get(ChronoField.DAY_OF_MONTH) : 1;

                int hour = accessor.isSupported(ChronoField.HOUR_OF_DAY) ? accessor.get(ChronoField.HOUR_OF_DAY) : 0;
                int minute = accessor.isSupported(ChronoField.MINUTE_OF_HOUR) ? accessor.get(ChronoField.MINUTE_OF_HOUR) : 0;
                int second = accessor.isSupported(ChronoField.SECOND_OF_MINUTE) ? accessor.get(ChronoField.SECOND_OF_MINUTE) : 0;
                int nano = accessor.isSupported(ChronoField.NANO_OF_SECOND) ? accessor.get(ChronoField.NANO_OF_SECOND) : 0;

                LocalDateTime ldt = LocalDateTime.of(year, month, day, hour, minute, second, nano);
                return ldt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();

            } catch (DateTimeParseException ignored) {}
        }

        throw new IllegalArgumentException("Cannot parse date: " + input);
    }
}
