package integration;

/**
 * This class creates an instance of each registry and provides access to them.
 */
public class RegistryCreator 
{
    private ItemRegistry itemRegistry;
    private AccountingRegistry accountingRegistry;

    /**
     * Creates a new instance of the RegistryCreator class and initializes the item and accounting registries.
     */
    public RegistryCreator()
    {
        itemRegistry = new ItemRegistry();
        accountingRegistry = new AccountingRegistry();
    }

    /**
     * Returns the item registry.
     * 
     * @return the value of itemRegistry.
     */
    public ItemRegistry getItemRegistry()
    {
        return itemRegistry;
    }

    /**
     * Returns the accounting registry.
     * 
     * @return the value of accountingRegistry.
     */
    public AccountingRegistry getAccountingRegistry()
    {
        return accountingRegistry;
    }
}
