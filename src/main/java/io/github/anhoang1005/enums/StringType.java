package io.github.anhoang1005.enums;

/**
 * Represents different types of string formats that can be validated and processed.
 * This enum provides a comprehensive list of common string formats used in applications.
 *
 * @author anhoang1005
 * @since 1.0.0
 */
public enum StringType {
    /**
     * Email address format
     */
    EMAIL("EMAIL"),
    /**
     * Phone number format
     */
    PHONE("PHONE"),
    /**
     * URL/URI format
     */
    URL("URL"),
    /**
     * IPv4 or IPv6 address format
     */
    IP_ADDRESS("IP_ADDRESS"),
    /**
     * HTML markup format
     */
    HTML("HTML"),
    /**
     * Hexadecimal color code format
     */
    HEX_COLOR("HEX_COLOR"),
    /**
     * Universal Unique Identifier format
     */
    UUID("UUID"),
    /**
     * Date string format
     */
    DATE("DATE"),
    /**
     * DateTime string format
     */
    DATETIME("DATE"),
    /**
     * Currency amount format
     */
    CURRENCY("CURRENCY"),
    /**
     * Postal/ZIP code format
     */
    ZIP_CODE("ZIP_CODE"),
    /**
     * Base64 encoded string format
     */
    BASE64("BASE64"),
    /**
     * JSON string format
     */
    JSON("JSON"),
    /**
     * XML string format
     */
    XML("XML"),
    /**
     * Regular expression pattern format
     */
    REGEX("REGEX"),
    /**
     * File system path format
     */
    PATH("PATH"),
    /**
     * MAC address format
     */
    MAC_ADDRESS("MAC_ADDRESS"),
    /**
     * Domain name format
     */
    DOMAIN_NAME("DOMAIN_NAME"),
    /**
     * File name format
     */
    FILE_NAME("FILE_NAME"),
    /**
     * Non-Latin text (Unicode) format
     */
    UNICODE("UNICODE"),
    /**
     * Unknown or undefined string format
     */
    UNKNOWN("UNKNOWN");

    private final String code;

    StringType() {
        this.code = name();
    }

    StringType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static StringType fromCode(String code) {
        for (StringType type : StringType.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return UNKNOWN;
    }

    public static StringType fromName(String name) {
        for (StringType type : StringType.values()) {
            if (type.name().equals(name)) {
                return type;
            }
        }
        return UNKNOWN;
    }

    @Override
    public String toString() {
        return code != null ? code : name();
    }
}
