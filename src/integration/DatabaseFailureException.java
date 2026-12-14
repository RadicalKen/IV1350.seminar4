package integration;

/**
 * This exception will be thrown when the database cannot be accessed.
 */
public class DatabaseFailureException extends RuntimeException
{
    private final String failedItemId;

    /**
     * Creates a new instance that describes the database failure when looking up an item.
     * 
     * @param failedItemId the item identifier that was being looked up at the time of failure.
     * @param message description of the database failure.
     */
    public DatabaseFailureException(String failedItemId, String message)
    {
        super(message + " (Item ID at time of failure: " + failedItemId + ").");
        this.failedItemId = failedItemId;
    }

    /**
     * Getter function for the item ID that was input at the time of failure.
     * 
     * @return the item identifier that was being looked up.
     */
    public String getFailedItemId()
    {
        return failedItemId;
    }
}
