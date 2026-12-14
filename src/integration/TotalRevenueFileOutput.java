package integration;

import model.Observer;
import util.Amount;
import util.FileLogger;
import util.Logger;

/**
 * This class is responsible for writing the revenue to a file.
 */
public class TotalRevenueFileOutput implements Observer
{
    private Amount totalRevenue;
    private final Logger logger;

    /**
     * Creates a new instance that logs the total revenue to a file.
     */
    public TotalRevenueFileOutput()
    {
        this.totalRevenue = new Amount(0.0);
        this.logger = new FileLogger();
    }

    /**
     * Updates the total revenue with the paid for sale's revenue.
     * @param saleTotal The total cost, including the VAT, of the paid sale.
     */
    @Override
    public void newSale(Amount saleTotal)
    {
        totalRevenue = new Amount(totalRevenue.getAmount() + saleTotal.getAmount());
        logger.log("Total revenue of today: " + totalRevenue.getAmount() + " SEK");
    }
}
