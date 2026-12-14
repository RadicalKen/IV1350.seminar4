package view;

import controller.Controller;
import model.SaleDTO; //This is only for the sample execution.
import integration.TotalRevenueFileOutput;
import integration.DatabaseFailureException;
import integration.InvalidItemIdException;
import integration.ItemDTO; //This is only for the sample execution.
import util.Amount; //This is only for the sample execution.
import util.FileLogger;
import util.Logger;

/**
 * This is not a real view, but a placeholder for the real view.
 * Said placeholder can run a sameple execution of the program.
 */
public class View 
{
    private Controller contr;
    private Logger logger = new FileLogger();

    /**
     * Creates a new instance of the View class.
     * 
     * @param controller The controller that the view will use to communicate with the model.
     */
    public View(Controller contr)
    {
        this.contr = contr;
        this.contr.addObserver(new TotalRevenueView());
        this.contr.addObserver(new TotalRevenueFileOutput());
    }

    /**
     * Runs a sample execution of the program, demonstrating the flow of a sale.
     */
    public void sampleExecution()
    {
        SaleDTO saleDTO = new SaleDTO();
        contr.startSale(saleDTO);
        System.out.println("Sale started.\n");

        ItemDTO itemInfo1 = new ItemDTO();
        Amount quantity1 = new Amount(1.0);
        sampleRegisterItem(saleDTO, itemInfo1, "123abc", quantity1);

        ItemDTO itemInfo2 = new ItemDTO();
        Amount quantity2 = new Amount(2.0);
        sampleRegisterItem(saleDTO, itemInfo2, "123abc", quantity2);

        ItemDTO itemInfo3 = new ItemDTO();
        Amount quantity3 = new Amount(3.0);
        sampleRegisterItem(saleDTO, itemInfo3, "456def", quantity3);

        ItemDTO itemInfoFail = new ItemDTO();
        Amount quantityFail = new Amount(3.0);
        sampleRegisterItem(saleDTO, itemInfoFail, "dbFail1337", quantityFail);

        ItemDTO itemInfoFail2 = new ItemDTO();
        Amount quantityFail2 = new Amount(3.0);
        sampleRegisterItem(saleDTO, itemInfoFail2, "mlg67", quantityFail2);

        Amount paidAmt = new Amount(500.0);
        contr.pay(saleDTO, paidAmt);

        SaleDTO saleDTO2 = new SaleDTO();
        contr.startSale(saleDTO2);
        System.out.println("Sale started.\n");

        ItemDTO itemInfo11 = new ItemDTO();
        Amount quantity11 = new Amount(5.0);
        sampleRegisterItem(saleDTO2, itemInfo11, "123abc", quantity11);

        ItemDTO itemInfo22 = new ItemDTO();
        Amount quantity22 = new Amount(7.0);
        sampleRegisterItem(saleDTO2, itemInfo22, "123abc", quantity22);

        ItemDTO itemInfo33 = new ItemDTO();
        Amount quantity33 = new Amount(3.0);
        sampleRegisterItem(saleDTO2, itemInfo33, "456def", quantity33);

        ItemDTO itemInfoFail22 = new ItemDTO();
        Amount quantityFail22 = new Amount(3.0);
        sampleRegisterItem(saleDTO2, itemInfoFail22, "dbFail1337", quantityFail22);

        ItemDTO itemInfoFail222 = new ItemDTO();
        Amount quantityFail222 = new Amount(3.0);
        sampleRegisterItem(saleDTO2, itemInfoFail222, "mlg67", quantityFail222);

        Amount paidAmt2 = new Amount(1000.0);
        contr.pay(saleDTO2, paidAmt2);
    }

    /**
     * This method is used to register and print the registered item to the view to showcase how an item is added during a sale.
     * @param saleDTO The current sale.
     * @param itemInfo The ItemDTO that is to be filled with information about an item.
     * @param itemIdentifier The identifier of said item.
     * @param quantity The quantity of the item.
     */
    public void sampleRegisterItem(SaleDTO saleDTO, ItemDTO itemInfo, String itemIdentifier, Amount quantity)
    {
        try
        {
            contr.registerItem(saleDTO, itemInfo, itemIdentifier, quantity);
            printRegisteredItem(saleDTO, itemIdentifier, quantity);
        }
        catch (InvalidItemIdException exc)
        {
            System.out.println("The item ID " + exc.getInvalidItemId() + " is invalid. No item in the database has this ID.");
        }
        catch (DatabaseFailureException exc)
        {
            System.out.println("The item could not be looked up due to a database failure. Please tery again.");
            logger.log(exc.getMessage());
        }
        
    }

    /**
     * Prints the details of the registered item and the current sale totals.
     * 
     * @param currentSale The current sale that is being processed.
     * @param itemIdentifier The identifier of the item being printed.
     * @param quantity The quantity of the item being printed.
     */
    private void printRegisteredItem(SaleDTO currentSale, String itemIdentifier, Amount quantity)
    {
        ItemDTO registeredItem = currentSale.getItems().get(itemIdentifier);
        System.out.println("Add " + quantity.getAmount() + " item(s) with item id " + itemIdentifier + ":");
        System.out.println("Item ID: " + registeredItem.getItemId());
        System.out.println("Item name: " + registeredItem.getName());
        System.out.println("Item price: " + registeredItem.getPrice().getAmount() + " SEK");
        System.out.println("Item VAT rate: " + registeredItem.getVatRate()*100 + "%");
        System.out.println("Item description: " + registeredItem.getDescription()+"\n");

        System.out.println("Total cost (incl VAT): " + currentSale.runningTotal.getAmount() + " SEK");
        System.out.println("Total VAT: " + currentSale.totalVat.getAmount() + " SEK\n");
    }
}
