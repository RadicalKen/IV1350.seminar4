package util;

/**
 * Defines a log writer that will have its destination set by the implementing class.
 */
public interface Logger 
{
    /**
     * This prints the message to the log.
     * 
     * @param message The message that is to be logged.
     */
    void log(String message);
}
