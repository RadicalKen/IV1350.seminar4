package integration;

import java.util.List;
import java.util.ArrayList;

import util.Amount;
import model.Sale;

/**
 * This class represents the item registry, which is responsible for looking up items in an external system.
 * It stores predefined items in a catalog to simulate the behavior of an external system.
 */
public class ItemRegistry 
{
    private static final String SIMULATED_DB_FAILURE_ID = "dbFail1337";
    private final List<ItemDTO> catalog = new ArrayList<>();
    /**
     * Creates a new instance of the ItemRegistry class.
     */
    public ItemRegistry()
    {
        addSampleItems();
    }

    /**
     * Looks up an item in the external system and returns the updated item DTO.
     * 
     * @param itemInfo The DTO that is to be filled with information about the to be looked up item.
     * @param itemIdentifier The identifier of the item to be looked up.
     * @param quantity The quantity of the item to be looked up.
     * @return The updated item DTO of the looked up item.
     * @throws InvalidItemIdException If no item with <code>itemIdentifier</code> exists in the catalog.
     * @throws DatabaseFailureException If the database cannot be accessed.
     */
    public ItemDTO lookUpItem(ItemDTO itemInfo, String itemIdentifier, Amount quantity) throws InvalidItemIdException
    {
        if (SIMULATED_DB_FAILURE_ID.equals(itemIdentifier))
        {
            throw new DatabaseFailureException(itemIdentifier, "Failed to connect to item catalog database.");
        }

        for (ItemDTO item : catalog)
        {
            if (item.getItemId().equals(itemIdentifier))
            {
                return new ItemDTO(item.getItemId(), item.getName(), item.getDescription(), item.getPrice(), item.getVatRate(), quantity);
            }
        }
        throw new InvalidItemIdException(itemIdentifier);
    }

    /**
     * Records the completed sale in the external inventory system. (Not really, let's just pretend that it does).
     * 
     * @param paidSale The {@link Sale} that has been completed and paid for.
     */
    public void saleRecord(Sale paidSale)
    {
        System.out.println("Item registry updated with completed sale.");
    }

    /**
     * Adds sample items to the catalog.
     */
    private void addSampleItems()
    {
        catalog.add(new ItemDTO("123abc", "BigWheel Oatmeal", "BigWheel Oatmeal 500g, whole grain oats, high fiber gluten free", new Amount(29.90), 0.06, new Amount(1)));
        catalog.add(new ItemDTO("456def", "YouGoGo Bruhberry", "YouGoGo Bruhberry 240g, low sugar yoghurt bruhberry flavor", new Amount(14.90), 0.06, new Amount(1)));
        catalog.add(new ItemDTO("67shiba", "Monster Ultra Vice Guavana", "500ml energy drink with zero sugar and a lot of caffeine. Tastes pretty good!", new Amount(12.90), 0.12, new Amount(1)));
    }
}
