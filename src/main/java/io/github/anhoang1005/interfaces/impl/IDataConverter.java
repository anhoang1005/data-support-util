package io.github.anhoang1005.interfaces.impl;

import io.github.anhoang1005.enums.DataType;
import io.github.anhoang1005.interfaces.DataConverter;
import io.github.anhoang1005.model.DataDetail;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class IDataConverter implements DataConverter {

    //Detected number type: short, int, long, float, double, BigInteger, BigDecimal
    @Override
    public DataDetail detectAndConvertStringToNumber(String value) {

        if (value == null) {
            throw new IllegalArgumentException("Cannot convert null to number type");
        }
        if (value.isEmpty()) {
            throw new IllegalArgumentException("Cannot convert empty string to number type");
        }

        Object obj = null;
        DataDetail dataDetail = null;
        boolean stop = false;
        try {
            obj = Short.parseShort(value);
            if (obj instanceof Short) {
                dataDetail = new DataDetail(obj, DataType.SHORT, null);
                stop = true;
            }
        } catch (Exception ignored) {
        }

        if (!stop) {
            try {
                obj = Integer.parseInt(value);
                if (obj instanceof Integer) {
                    dataDetail = new DataDetail(obj, DataType.INTEGER, null);
                    stop = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!stop) {
            try {
                obj = Long.parseLong(value);
                if (obj instanceof Long) {
                    dataDetail = new DataDetail(obj, DataType.LONG, null);
                    stop = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!stop) {
            try {
                obj = new BigInteger(value);
                if (obj instanceof BigInteger) {
                    dataDetail = new DataDetail(obj, DataType.BIGINTEGER, null);
                    stop = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!stop) {
            try {
                if (value.length() <= 15 && !value.contains("e") && !value.contains("E")) {
                    obj = Float.parseFloat(value);
                    dataDetail = new DataDetail(obj, DataType.FLOAT, null);
                    stop = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!stop) {
            try {
                if (value.length() <= 16) {
                    obj = Double.parseDouble(value);
                    dataDetail = new DataDetail(obj, DataType.DOUBLE, null);
                    stop = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!stop) {
            try {
                obj = new BigDecimal(value);
                if (obj instanceof BigDecimal) {
                    dataDetail = new DataDetail(obj, DataType.BIGDECIMAL, null);
                    stop = true;
                }
            } catch (Exception ignored) {
            }
        }
        if (!stop) {
            throw new IllegalArgumentException(String.format("Cannot convert '%s' to number type", value));
        } else {
            return dataDetail;
        }
    }

    @Override
    public String localDateTimeToString(LocalDateTime value, String pattern) {
        try {
            if (value == null) {
                throw new IllegalArgumentException("Cannot convert null to string with pattern: " + pattern);
            }
            if (pattern == null) {
                pattern = "yyyy-MM-dd HH:mm:ss";
            }
            return value.format(java.time.format.DateTimeFormatter.ofPattern(pattern));
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot convert LocalDateTime to string with pattern: " + pattern);
        }
    }

    @Override
    public String localDateToString(LocalDate value, String pattern) {
        try {
            if (value == null) {
                throw new IllegalArgumentException("Cannot convert null to string with pattern: " + pattern);
            }
            if (pattern == null) {
                pattern = "yyyy-MM-dd";
            }
            return value.format(java.time.format.DateTimeFormatter.ofPattern(pattern));
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot convert LocalDate to string with pattern: " + pattern);
        }
    }

    @Override
    public String localTimeToString(LocalTime value, String pattern) {
        try {
            if (value == null) {
                throw new IllegalArgumentException("Cannot convert null to string with pattern: " + pattern);
            }
            if (pattern == null) {
                pattern = "HH:mm:ss";
            }
            return value.format(java.time.format.DateTimeFormatter.ofPattern(pattern));
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot convert LocalTime to string with pattern: " + pattern);
        }
    }

    @Override
    public Long LocalDateTimeToTimestamp(LocalDateTime value, String pattern) {
        try {
            if (value == null) {
                throw new IllegalArgumentException("Cannot convert null to timestamp with pattern: " + pattern);
            }
            if (pattern == null) {
                pattern = "yyyy-MM-dd HH:mm:ss";
            }
            return value.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot convert LocalDateTime to timestamp with pattern: " + pattern);
        }
    }

    @Override
    public Long detectAndConvertToTimestamp(String value) {
        try {
            if (value == null) {
                throw new IllegalArgumentException("Cannot convert null to timestamp");
            }
            return Long.parseLong(value);
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot convert string to timestamp");
        }
    }

}
