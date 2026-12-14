package integration;

/**
 * This exception is thrown when the cashier enters an invalid item ID.
 */
public class InvalidItemIdException extends Exception
{
    private final String invalidItemId;

    /**
     * Creates a new instance that shows that the given ID is invalid.
     * 
     * @param invalidItemId The invalid item ID.
     */
    public InvalidItemIdException(String invalidItemId)
    {
        super("Could not find item with identifier:  " + invalidItemId);
        this.invalidItemId = invalidItemId;
    }

    /**
     * Getter for the item ID that is invalid.
     * 
     * @return The invalid item ID.
     */
    public String getInvalidItemId()
    {
        return invalidItemId;
    }
}
