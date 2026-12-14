package view;

import model.Observer;
import util.Amount;

/**
 * Displays the cumulative revenue from all completed sales on the user interface.
 */
public class TotalRevenueView implements Observer
{
    private Amount totalRevenue = new Amount();

    /**
     * Updates the accumulated total revenue with the paid for sale's total and prints it.
     * @param saleTotal The total cost, including VAT, of the paid for sale.
     */
    @Override
    public void newSale(Amount saleTotal)
    {
        totalRevenue = new Amount(totalRevenue.getAmount() + saleTotal.getAmount());
        System.out.println("Total revenue of today: " + totalRevenue.getAmount() + "SEK");
    }
}
