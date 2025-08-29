package io.github.anhoang1005.utils;


import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Constants {

    public static final String EMAIL_PATTERN = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    public static final String PHONE_PATTERN = "^\\+?[1-9][0-9]{7,14}$";
    public static final String URL_PATTERN = "^(https?:\\/\\/)?([\\w\\-])+\\.{1}([a-zA-Z]{2,63})([\\/\\w-]*)*\\/?\\??([^#\\n\\r]*)?#?([^\\n\\r]*)$";
    public static final String IP_PATTERN = "^(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$|^([0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$";
    public static final String UUID_PATTERN = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";
    public static final String HEX_COLOR_PATTERN = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$";
    public static final String TIME_PATTERN = "^([01]?[0-9]|2[0-3]):[0-5][0-9](:[0-5][0-9])?$";
    public static final String DATETIME_PATTERN = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}(\\.\\d+)?(Z|[+-]\\d{2}:\\d{2})?$";
    public static final String CURRENCY_PATTERN = "^\\$?\\d+(,\\d{3})*(\\.\\d{2})?$";
    public static final String ZIP_CODE_PATTERN = "^\\d{5}(-\\d{4})?$";
    public static final String BASE64_PATTERN = "^(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?$";
    public static final String JSON_PATTERN = "^\\{.*\\}$|^\\[.*\\]$";
    public static final String XML_PATTERN = "^<[^>]+>([^<]+</[^>]+>)?$";
    public static final String HTML_PATTERN = "^<[^>]+>$|^<[^>]+>.*</[^>]+>$";
    public static final String REGEX_PATTERN = "^/(.+)/(i|g|m|s|u|y)*$";
    public static final String PATH_PATTERN = "^(/[^/ ]*)+/?$";
    public static final String MAC_ADDRESS_PATTERN = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$";
    public static final String DATE_PATTERN = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$";
    public static final String NUMBER_PATTERN = "^-?\\d*\\.?\\d+$";
    public static final String BOOLEAN_PATTERN = "^(true|false|1|0)$";

    public static final Pattern ISO_REGEX = Pattern.compile("\\d{4}-\\d{2}-\\d{2}T.*");
    public static final Pattern DATETIME_REGEX = Pattern.compile(".*\\d{2}:\\d{2}:\\d{2}.*");
    public static final Pattern DATE_REGEX = Pattern.compile("\\d{4}[-/]\\d{1,2}[-/]\\d{1,2}|\\d{1,2}[-/]\\d{1,2}[-/]\\d{4}");
    public static final Pattern MONTH_YEAR_REGEX = Pattern.compile("\\d{4}[-/]\\d{1,2}|\\d{1,2}[-/]\\d{4}");
    public static final Pattern YEAR_REGEX = Pattern.compile("\\d{4}");

    public static final List<String> ISO_PATTERNS = List.of(
            "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
            "yyyy-MM-dd'T'HH:mm:ssXXX",
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            "yyyy-MM-dd'T'HH:mm:ss.SSS",
            "yyyy-MM-dd'T'HH:mm:ss"
    );

    public static final List<String> DATETIME_PATTERNS = List.of(
            "dd/MM/yyyy HH:mm:ss.SSS", "MM/dd/yyyy HH:mm:ss.SSS", "yyyy/MM/dd HH:mm:ss.SSS",
            "dd/MM/yyyy HH:mm:ss", "MM/dd/yyyy HH:mm:ss", "yyyy/MM/dd HH:mm:ss",
            "d/M/yyyy HH:mm:ss", "d/MM/yyyy HH:mm:ss", "dd/M/yyyy HH:mm:ss"
    );

    public static final List<String> AM_PM_PATTERNS = List.of(
            "dd-MM-yyyy hh:mm:ss a", "MM-dd-yyyy hh:mm:ss a",
            "dd/MM/yyyy hh:mm:ss a", "MM/dd/yyyy hh:mm:ss a"
    );

    public static final List<String> DATE_PATTERNS = List.of(
            "dd/MM/yyyy", "MM/dd/yyyy", "yyyy/MM/dd",
            "d/M/yyyy", "d/MM/yyyy", "dd/M/yyyy",
            "yyyy/M/d", "yyyy/MM/d", "yyyy/M/dd"
    );

    public static final List<String> MONTH_YEAR_PATTERNS = List.of(
            "yyyy/MM", "yyyy/M", "MM/yyyy", "M/yyyy"
    );

    public static final List<String> YEAR_PATTERNS = List.of(
            "yyyy"
    );
}
