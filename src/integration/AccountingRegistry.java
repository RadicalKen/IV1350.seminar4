package integration;

import model.Sale;

/**
 * This class represents the external accounting system that records completed sales.
 */
public class AccountingRegistry 
{
    /**
     * Creates a new instance of the AccountingRegistry class.
     */
    public AccountingRegistry()
    {
        
    }

    /**
     * Records the completed sale in the external accounting system (Not really, it's just a placeholder).
     * 
     * @param paidSale The {@link Sale} that has been completed and paid for.
     */
    public void saleRecord(Sale paidSale)
    {
        System.out.println("Accounting registry updated with completed sale.");
    }
}
