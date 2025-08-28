package io.github.anhoang1005.interfaces;

import io.github.anhoang1005.model.DataDetail;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public interface DataConverter {
    DataDetail detectAndConvertStringToNumber(String value);

    String localDateTimeToString(LocalDateTime value, String pattern);

    String localDateToString(LocalDate value, String pattern);

    String localTimeToString(LocalTime value, String pattern);

    Long LocalDateTimeToTimestamp(LocalDateTime value, String pattern);

    Long detectAndConvertToTimestamp(String value);

}
