package io.github.anhoang1005.utils;


public class Constants {

    public static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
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

}
