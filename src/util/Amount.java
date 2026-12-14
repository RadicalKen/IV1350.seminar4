package util;

/**
 * This class represents a numerical amount or quantity.
 */
public class Amount 
{
    private final double amount;

    /**
     * Creates a new instance of the Amount class with value zero.
     */
    public Amount()
    {
        this.amount = 0.0;
    }

    /**
     * Creates a new instance of the Amount class with the specified value.
     * 
     * @param amount The numerical value of the amount.
     */
    public Amount(double amount)
    {
        this.amount = amount;
    }

    /**
     * Getter function for retrieving the numerical value of the amount.
     * 
     * @return The numerical value of the amount.
     */
    public double getAmount()
    {
        return amount;
    }
}
