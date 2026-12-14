package model;

import util.Amount;

/**
 * This class represents the cash register, which keeps track of its balance.
 */
public class CashRegister 
{
    private Amount balance;

    /**
     * Creates a new instance of the CashRegister class with an initial balance of zero.
     */
    public CashRegister()
    {
        this.balance = new Amount(0.0);
    }

    /**
     * Creates a new instance of the CashRegister class with a specified initial balance.
     *
     * @param initialBalance The initial balance of the cash register.
     */
    public CashRegister (Amount initialBalance)
    {
        this.balance = initialBalance;
    }

    /**
     * Adds the amount of the payment to the balance of the cash register.
     *
     * @param paidAmount The amount of the payment to be added.
     */
    public void addPayment(Amount paidAmount)
    {
        double newBalance = this.balance.getAmount() + paidAmount.getAmount();
        this.balance = new Amount(newBalance);
    }

    /**
     * Returns the current balance of the cash register.
     *
     * @return The current balance as an Amount object.
     */
    public Amount getBalance()
    {
        return balance;
    }
}
