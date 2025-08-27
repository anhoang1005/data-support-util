package io.github.anhoang1005.enums;

/**
 * Represents the supported data types in the data-support-util library.
 * This enum provides a comprehensive list of data types that can be used for type conversion,
 * validation, and data manipulation operations.
 *
 * @author anhoang1005
 * @since 1.0.0
 */
public enum DataType {
    // Primitive and wrapper types
    STRING("String"),
    SHORT("short"),
    INTEGER("Integer"),
    LONG("Long"),
    FLOAT("Float"),
    DOUBLE("Double"),
    BOOLEAN("Boolean"),
    BYTE("Byte"),
    CHAR("Char"),

    // Date and Time types
    DATE("Date"),
    DATETIME("DateTime"),
    TIME("Time"),
    LOCALDATE("LocalDate"),
    LOCALTIME("LocalTime"),
    LOCALDATETIME("LocalDateTime"),
    DURATION("Duration"),
    TIMESTAMP("Timestamp"),
    PERIOD("Period"),

    // Collection types
    ARRAY("Array"),
    LIST("List"),
    MAP("Map"),
    SET("Set"),

    // Number types
    BIGINTEGER("BigInteger"),
    BIGDECIMAL("BigDecimal"),

    // Special types
    BINARY("Binary"),
    ENUM("Enum"),
    JSON("Json"),
    XML("Xml"),
    UUID("UUID"),
    URL("URL"),
    OBJECT("Object"),

    //Unknow
    UNKNOW("Unknow");


    private final String code;

    /**
     * Constructs a DataType enum with the specified code.
     *
     * @param code The string representation of the data type
     */
    DataType(String code) {
        this.code = code;
    }

    /**
     * Returns the string code representation of this data type.
     *
     * @return The data type's code as a String
     */
    public String getCode() {
        return code;
    }

    /**
     * Finds a DataType enum value based on its string code representation.
     *
     * @param code The string code to look up
     * @return The matching DataType enum value, or null if not found
     */
    public static DataType fromCode(String code) {
        for (DataType dataType : DataType.values()) {
            if (dataType.getCode().equals(code)) {
                return dataType;
            }
        }
        return null;
    }

    /**
     * Returns the string representation of this data type.
     *
     * @return The data type's code
     */
    @Override
    public String toString() {
        return code;
    }
}
