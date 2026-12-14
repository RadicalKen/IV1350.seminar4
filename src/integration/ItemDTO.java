package integration;

import util.Amount;

/**
 * This class is a DTO that contains information about an item.
 */
public class ItemDTO 
{
    private final String itemId;
    private final String name;
    private final String description;
    private final Amount price;
    private final double vatRate;
    public Amount quantity;

    /**
     * Creates an empty item DTO.
     */
    public ItemDTO()
    {
        this("", "", "", new Amount(0.0), 0.0, new Amount(0.0));
    }

    /**
     * Creates a populated item DTO.
     * @param itemId The unique identifier for the item.
     * @param name The name of the item.
     * @param description Description of the item.
     * @param price The price of the item.
     * @param vatRate The VAT rate of the item.
     * @param quantity The quantity of the item.
     */
    public ItemDTO(String itemId, String name, String description, Amount price, double vatRate, Amount quantity)
    {
        this.itemId = itemId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.vatRate = vatRate;
        this.quantity = quantity;
    }
    /**
     * Getter for the item ID.
     *
     * @return The unique identifier for the item.
     */
    public String getItemId()
    {
        return itemId;
    }

    /**
     * Getter for the item name.
     *
     * @return The name of the item.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Getter for the item description.
     *
     * @return The description of the item.
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * Getter for the item price.
     *
     * @return The price of the item.
     */
    public Amount getPrice()
    {
        return price;
    }

    /**
     * Getter for the VAT rate.
     *
     * @return The VAT rate of the item.
     */
    public double getVatRate()
    {
        return vatRate;
    }

    /**
     * Getter for the item quantity.
     *
     * @return The quantity of the item.
     */
    public Amount getQuantity()
    {
        return quantity;
    }
}
