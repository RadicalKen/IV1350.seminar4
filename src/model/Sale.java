package model;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

import integration.ItemDTO;
import integration.Printer;
import util.Amount;

/**
 * This class represents the current sale.
 */
public class Sale 
{
    private SaleDTO saleDTO;
    private Receipt receipt;
    private final List<Observer> observers = new ArrayList<>();

    /**
     * Creates a new instance of the Sale class.
     * 
     * @param saleDTO is the provided {@link SaleDTO} that contains information about the sale.
     */
    public Sale(SaleDTO saleDTO)
    {
        this.saleDTO = saleDTO;
    }

    /**
     * Adds an item to the current sale.
     * 
     * @param currentSale The current sale that is being processed.
     * @param itemInfo The information about the item being added to the sale.
     */
    public void addItem(SaleDTO currentSale, ItemDTO itemInfo)
    {
        HashMap<String, ItemDTO> items = currentSale.getItems();
        String itemId = itemInfo.getItemId();

        if (items.containsKey(itemId)) 
        {
            mergeQuantity(items.get(itemId), itemInfo);
        }
        else
        {
            items.put(itemId, itemInfo);
        }
    }

    /**
     * Processes the payment for the current sale.
     * 
     * @param currentSale The current sale that is being processed.
     * @param paidAmt The amount paid by the customer.
     */
    public void pay(SaleDTO currentSale, Amount paidAmt)
    {
        double totalAmount = currentSale.runningTotal.getAmount();
        double paidAmount = paidAmt.getAmount();

        currentSale.paidAmount = paidAmt;
        currentSale.change = new Amount(paidAmount - totalAmount);

        this.receipt = new Receipt(this);
        notifyObservers(currentSale.getRunningTotal());
    }

    /**
     * Prints the receipt of the current sale.
     * 
     * @param printer The {@link Printer} that will be used to print the receipt.
     */
    public void printReceipt(Printer printer)
    {
        printer.printReceipt(this.receipt);
    }

    /**
     * Recalculates the running total and total VAT of the current sale.
     * 
     * @param currentSale The current sale that is being processed.
     */
    public void recalculateTotals(SaleDTO currentSale)
    {
        double netTotal = 0.0;
        double vatTotal = 0.0;

        for (ItemDTO item : currentSale.getItems().values())
        {
            double qty = item.getQuantity().getAmount();
            double unitPrice = item.getPrice().getAmount();
            double lineNet = unitPrice * qty;
            netTotal += lineNet;
            vatTotal += lineNet * item.getVatRate();
        }

        currentSale.totalVat = new Amount(vatTotal);
        currentSale.runningTotal = new Amount(netTotal + vatTotal);
    }

    /**
     * Merges the quantity of a newly registered item into an existing item DTO.
     *
     * @param existingItem The item DTO already stored in the sale.
     * @param newItem      The newly registered item DTO with additional quantity.
     */
    private void mergeQuantity(ItemDTO existingItem, ItemDTO newItem) 
    {
        double combinedQuantity = existingItem.getQuantity().getAmount() + newItem.getQuantity().getAmount();
        existingItem.quantity = new Amount(combinedQuantity);
    }

    /**
     * Adds an observer that will be notified when a sale is completed.
     * @param observer The observer that will be registered.
     */
    public void addObserver(Observer observer)
    {
        observers.add(observer);
    }

    /**
     * Adds multiple observers that are to be notified when a sale is paid fore and completed.
     * @param observersToAdd The observers that are to be registered.
     */
    public void addObservers(List<Observer> observersToAdd)
    {
        for (Observer obs : observersToAdd)
        {
            addObserver(obs);
        }
    }

    /**
     * Notify the observers.
     * @param saleTotal The revenue from the paid for sale.
     */
    private void notifyObservers(Amount saleTotal)
    {
        for (Observer obs : observers)
        {
            obs.newSale(saleTotal);
        }
    }

    /**
     * Getter for the SaleDTO.
     * 
     * @return the {@link saleDTO} of this sale.
     */
    public SaleDTO getSaleDTO()
    {
        return saleDTO;
    }
}
