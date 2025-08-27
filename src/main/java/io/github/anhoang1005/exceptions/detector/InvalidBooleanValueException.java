package io.github.anhoang1005.exceptions.detector;


/**
 * Exception thrown when a value cannot be properly converted to or interpreted as a boolean.
 * This can occur in scenarios such as:
 * <ul>
 *   <li>Invalid string representations (not "true"/"false")</li>
 *   <li>Invalid numeric values (not 0/1)</li>
 *   <li>Null values where boolean is required</li>
 *   <li>Malformed boolean expressions in configuration files</li>
 *   <li>Invalid boolean flags in command line arguments</li>
 * </ul>
 *
 * <p>This exception supports error codes to help identify specific validation failures.
 * Error codes can be used for internationalization or specific error handling.</p>
 *
 * <p>Example usage:</p>
 * <pre>
 * try {
 *     if (!isValidBoolean(value)) {
 *         throw new InvalidBooleanValueException("Invalid boolean value: " + value, "INVALID_BOOL_001");
 *     }
 * } catch (InvalidBooleanValueException e) {
 *     // Handle the exception
 * }
 * </pre>
 *
 * @since 1.0
 */
public class InvalidBooleanValueException extends Exception {

    private static final long serialVersionUID = 1L;

    private final String errorCode;

    /**
     * Constructs a new InvalidBooleanValueException with null as its detail message.
     */
    public InvalidBooleanValueException() {
        super();
        this.errorCode = null;
    }

    /**
     * Constructs a new InvalidBooleanValueException with the specified detail message.
     *
     * @param message the detail message explaining the reason for the exception
     */
    public InvalidBooleanValueException(String message) {
        super(message);
        this.errorCode = null;
    }

    /**
     * Constructs a new InvalidBooleanValueException with the specified detail message and error code.
     *
     * @param message   the detail message explaining the reason for the exception
     * @param errorCode the error code identifying the specific validation failure
     */
    public InvalidBooleanValueException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * Constructs a new InvalidBooleanValueException with the specified detail message and cause.
     *
     * @param message the detail message explaining the reason for the exception
     * @param cause   the cause of the exception
     */
    /**
     * Constructs a new InvalidBooleanValueException with the specified detail message, cause and error code.
     *
     * @param message   the detail message explaining the reason for the exception
     * @param cause     the cause of the exception
     * @param errorCode the error code identifying the specific validation failure
     */
    public InvalidBooleanValueException(String message, Throwable cause, String errorCode) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    /**
     * Constructs a new InvalidBooleanValueException with the specified cause.
     *
     * @param cause the cause of the exception
     */
    /**
     * Constructs a new InvalidBooleanValueException with the specified cause and error code.
     *
     * @param cause     the cause of the exception
     * @param errorCode the error code identifying the specific validation failure
     */
    public InvalidBooleanValueException(Throwable cause, String errorCode) {
        super(cause);
        this.errorCode = errorCode;
    }

    /**
     * Gets the error code associated with this exception.
     *
     * @return the error code, or null if no error code was specified
     */
    public String getErrorCode() {
        return errorCode;
    }
}
