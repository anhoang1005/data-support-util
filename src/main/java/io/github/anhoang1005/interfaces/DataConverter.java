package io.github.anhoang1005.interfaces;

import io.github.anhoang1005.model.DataDetail;

import java.time.LocalDateTime;

public interface DataConverter {
    DataDetail convertNumberTypeFromString(String value);

    String localDateTimeToString(String value);

    String localDateToString(String value);

    String localTimeToString(String value);

    Long LocalDateTimeToTimestamp(LocalDateTime value);

}
