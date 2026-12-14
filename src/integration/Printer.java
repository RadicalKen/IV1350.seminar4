package integration;

import model.Receipt;
/**
 * This class represents a printer, which is responsible for printing the receipt of a sale.
 */
public class Printer 
{
    /**
     * Creates a new instance of the Printer class.
     */
    public Printer()
    {

    }

    /**
     * Prints the receipt of the current sale.
     * 
     * @param receipt The receipt to be printed.
     */
    public void printReceipt(Receipt receipt)
    {
        System.out.println(receipt.toString());
    }
}
