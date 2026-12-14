package model;

import util.Amount;

/**
 * This defines an observer which will be notified when an update happens.
 */
public interface Observer
{
    /**
     * Called when a sale has been paid for and is completed.
     * 
     * @param saleTotal The total cost, including VAT, of the paid for sale.
     */
    void newSale(Amount saleTotal);
}
