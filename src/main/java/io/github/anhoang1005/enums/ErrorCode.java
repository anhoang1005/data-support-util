package io.github.anhoang1005.enums;

/**
 * Enum representing various error codes that can occur during data operations.
 * These codes cover validation, detection, and normalization processes.
 *
 * @author anhoang1005
 * @since 1.0.0
 */
public enum ErrorCode {
    // Validation Errors
    VALIDATION_FAILED("VAL001", "General validation error"),
    INVALID_DATA_TYPE("VAL002", "Invalid data type"),
    VALUE_OUT_OF_RANGE("VAL003", "Value is out of acceptable range"),
    REQUIRED_FIELD_MISSING("VAL004", "Required field is missing"),
    INVALID_FORMAT("VAL005", "Invalid data format"),

    // Detection Errors
    DETECTION_FAILED("DET001", "General detection error"),
    UNSUPPORTED_TYPE("DET002", "Unsupported data type"),
    AMBIGUOUS_TYPE("DET003", "Ambiguous data type detected"),
    PATTERN_MISMATCH("DET004", "Data pattern mismatch"),

    // Normalization Errors
    NORMALIZATION_FAILED("NOR001", "General normalization error"),
    CONVERSION_ERROR("NOR002", "Data conversion error"),
    INCOMPATIBLE_TYPES("NOR003", "Incompatible data types"),
    DATA_TRUNCATION("NOR004", "Data truncation occurred"),

    // General Errors
    INTERNAL_ERROR("GEN001", "Internal processing error"),
    INVALID_CONFIGURATION("GEN002", "Invalid configuration"),
    OPERATION_TIMEOUT("GEN003", "Operation timed out"),
    UNKNOWN_ERROR("GEN999", "Unknown error occurred");

    private final String code;
    private final String message;

    /**
     * Constructs an ErrorCode with the specified code and message.
     *
     * @param code    The error code
     * @param message The error message
     */
    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * Gets the error code.
     *
     * @return The error code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the error message.
     *
     * @return The error message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Finds an ErrorCode by its code value.
     *
     * @param code The error code to look up
     * @return The matching ErrorCode or null if not found
     */
    public static ErrorCode fromCode(String code) {
        for (ErrorCode error : ErrorCode.values()) {
            if (error.getCode().equals(code)) {
                return error;
            }
        }
        return null;
    }
}
