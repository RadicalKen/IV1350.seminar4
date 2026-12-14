package model;

import integration.ItemDTO;

/**
 * This class represents a receipt for a completed and paid sale, including change owed.
 */
public class Receipt 
{
    private final Sale paidSale;

    /**
     * Creates a new instance of the Receipt class for the paid sale.
     * 
     * @param paidSale The {@link Sale} that has been completed and paid for.
     */
    public Receipt(Sale paidSale)
    {
        this.paidSale = paidSale;
    }

    /**
     * Gets the paid sale associated with this receipt.
     *
     * @return The {@link Sale} that has been completed and paid for.
     */
    public Sale getPaidSale()
    {
        return paidSale;
    }

    /**
     * Returns a string representation of the receipt, including item details, totals, and change owed.
     *
     * @return A string representation of the receipt.
     */
    public String toString()
    {
        SaleDTO saleInfo = paidSale.getSaleDTO();
        StringBuilder receiptString = new StringBuilder();

        receiptString.append("--- Receipt ---\n");

        for (ItemDTO item : saleInfo.getItems().values())
        {
            receiptString.append(item.getName())
                    .append("  ")
                    .append(item.getQuantity().getAmount())
                    .append(" x ")
                    .append(item.getPrice().getAmount())
                    .append("\n");
        }

        receiptString.append("-------------------\n");
        receiptString.append("Total (incl. VAT): ").append(saleInfo.getRunningTotal().getAmount()).append("\n");
        receiptString.append("Total VAT: ").append(saleInfo.getTotalVat().getAmount()).append("\n");
        receiptString.append("Paid: ").append(saleInfo.getPaidAmount().getAmount()).append("\n");
        receiptString.append("Change: ").append(saleInfo.getChange().getAmount()).append("\n");
        receiptString.append("-------------------\n");

        return receiptString.toString();
    }
}
