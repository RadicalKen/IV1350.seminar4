package model;

import java.util.HashMap;

import integration.ItemDTO;
import util.Amount;
/**
 * This class is a DTO that contains information about a sale.
 */
public class SaleDTO 
{
    private final HashMap<String, ItemDTO> items;
    public Amount runningTotal;
    public Amount totalVat;
    Amount paidAmount;
    Amount change;
    /**
     * Creates an empty sale DTO.
     */
    public SaleDTO()
    {
        this.items = new HashMap<>();
        this.runningTotal = new Amount(0.0);
        this.totalVat = new Amount(0.0);
        this.paidAmount = new Amount(0.0);
        this.change = new Amount(0.0);
    }

    /**
     * Creates a populated sale DTO.
     * @param items The items in the sale.
     * @param runningTotal The running total of the sale.
     * @param totalVat The total VAT of the sale.
     * @param paidAmount The amount paid by the customer.
     * @param change The change owed to the customer.
     */
    public SaleDTO(HashMap<String, ItemDTO> items, Amount runningTotal, Amount totalVat, Amount paidAmount, Amount change) 
    {
        this.items = items;
        this.runningTotal = runningTotal;
        this.totalVat = totalVat;
        this.paidAmount = paidAmount;
        this.change = change;
    }

    /**
     * Gets the map of registered items keyed by item identifier.
     *
     * @return Map of {@link ItemDTO} objects.
     */
    public HashMap<String, ItemDTO> getItems() 
    {
        return items;
    }

    /**
     * Gets the running or final total including VAT.
     *
     * @return The total amount including VAT.
     */
    public Amount getRunningTotal() 
    {
        return runningTotal;
    }

    /**
     * Gets the total VAT.
     *
     * @return The total VAT amount.
     */
    public Amount getTotalVat() 
    {
        return totalVat;
    }

    /**
     * Gets the amount paid by the customer.
     *
     * @return The paid amount.
     */
    public Amount getPaidAmount() 
    {
        return paidAmount;
    }

    /**
     * Gets the change owed to the customer.
     *
     * @return The change amount.
     */
    public Amount getChange() 
    {
        return change;
    }
}
