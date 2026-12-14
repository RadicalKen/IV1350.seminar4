package controller;

import java.util.ArrayList;
import java.util.List;
import integration.RegistryCreator;
import integration.Printer;
import integration.ItemRegistry;
import integration.AccountingRegistry;
import integration.ItemDTO;
import model.SaleDTO;
import model.Sale;
import model.CashRegister;
import model.Observer;
import util.Amount;

import integration.InvalidItemIdException;

/**
 * This class represents the controller, which is responsible for making method calls to the model and integration layers.
 */
public class Controller 
{
    private RegistryCreator registryCreator;
    private Printer printer;
    private ItemRegistry itemRegistry;
    private AccountingRegistry accountingRegistry;
    private CashRegister cashRegister;
    private SaleDTO currentSale;
    private Sale sale;
    private List <Observer> observers = new ArrayList<>();

    /**
     * Creates a new instance of the Controller class.
     * 
     * @param registryCreator This is used to get the classes that handle calls to external systems.
     * @param printer Interface to printer.
     */
    public Controller(RegistryCreator registryCreator, Printer printer)
    {
        this.registryCreator = registryCreator;
        this.printer = printer;
        this.itemRegistry = registryCreator.getItemRegistry();
        this.accountingRegistry = registryCreator.getAccountingRegistry();
        this.cashRegister = new CashRegister();
    }

    /**
     * Method call to start a new sale.
     * 
     * @param currentSale The current sale that is being processed.
     */
    public void startSale(SaleDTO currentSale)
    {
        this.sale = new Sale(currentSale);
        this.sale.addObservers(observers);
    }

    /**
     * Method call to register an item to the current sale.
     * 
     * @param currentSale The current sale that is being processed.
     * @param iteminfo The information about the item being added to the sale.
     * @param itemIdentifier The identifier of the item being added to the sale.
     * @param quantity The quantity of the item being added to the sale.
     * @throws InvalidItemIdException If no item with <code>itemIdentifier</code> exists in the catalog.
     */
    public void registerItem(SaleDTO currentSale, ItemDTO iteminfo, String itemIdentifier, Amount quantity) throws InvalidItemIdException
    {
        ItemDTO lookedUpItem = itemRegistry.lookUpItem(iteminfo, itemIdentifier, quantity);
        this.sale.addItem(currentSale, lookedUpItem);
        this.sale.recalculateTotals(currentSale);
    }

    /**
     * Method call to process the payment for the current sale.
     * 
     * @param currentSale The current sale that is being processed.
     * @param paidAmt The amount paid by the customer.
     */
    public void pay(SaleDTO currentSale, Amount paidAmt)
    {
        this.sale.pay(currentSale, paidAmt);
        this.cashRegister.addPayment(paidAmt);
        this.sale.printReceipt(printer);
        itemRegistry.saleRecord(this.sale);
        accountingRegistry.saleRecord(this.sale);
    }

    /**
     * Registers an observer which will be notified when a sale is completed.
     * 
     * @param observer The observer that is to be registered.
     */
    public void addObserver(Observer observer)
    {
        observers.add(observer);
    }
}