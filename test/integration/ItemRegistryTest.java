package integration;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Amount;

class ItemRegistryTest
{
    private ItemRegistry itemRegistry;

    @BeforeEach
    void setUp()
    {
        itemRegistry = new ItemRegistry();
    }

    @AfterEach
    void tearDown()
    {
        itemRegistry = null;
    }

    @Test
    void testLookUpExistingItem() throws InvalidItemIdException
    {
        String existingId = "123abc";
        Amount quantity = new Amount(2.0);
        ItemDTO itemInfo = new ItemDTO();

        ItemDTO result = itemRegistry.lookUpItem(itemInfo, existingId, quantity);

        assertNotNull(result, "If the item exists in the catalog it should not return as null.");
        assertEquals(existingId, result.getItemId(), "The item ID should match the fetched item's ID.");
        assertEquals("BigWheel Oatmeal", result.getName(), "Item name should match the fetched item's name.");
        assertEquals(quantity.getAmount(), result.getQuantity().getAmount(), "The quantity that is given by the cashier should match the ItemDTO's quantity field.");
    }

    @Test
    void testLookUpInvalidItemId() throws InvalidItemIdException
    {
        String invalidId = "mlg67";
        Amount quantity = new Amount(3.0);
        ItemDTO itemInfo = new ItemDTO();

        try
        {
            itemRegistry.lookUpItem(itemInfo, invalidId, quantity);
            fail("Expected outcome is for the InvalidItemIdException to be thrown for invalid item ID: " + invalidId);
        }
        catch (InvalidItemIdException exc)
        {
            assertEquals(invalidId, exc.getInvalidItemId(), "Stored invalid item ID should match input.");
            assertNotNull(exc.getMessage(), "Exception message should not be null.");
            assertTrue(exc.getMessage().contains(invalidId), "Exception message should include the invalid item ID.");
        }

        ItemDTO validLookupAfterError = new ItemDTO();
        String validItemId = "123abc";
        Amount validQuantity = new Amount(2.0);
        validLookupAfterError = itemRegistry.lookUpItem(validLookupAfterError, validItemId, validQuantity);
        assertNotNull(validLookupAfterError, "Catalog should still return valid items after an exception is thrown.");
    }

    @Test
    void testDatabaseFailure() throws InvalidItemIdException
    {
        ItemDTO itemInfo = new ItemDTO();
        String idToFail = "dbFail1337";
        Amount quantity = new Amount(1.0);

        try
        {
            itemRegistry.lookUpItem(itemInfo, idToFail, quantity);
            fail("Expected DatabaseFailureException to be thrown for item ID: " + idToFail);
        }
        catch (DatabaseFailureException exc)
        {
            assertEquals(idToFail, exc.getFailedItemId(), "Failed item ID should match the input ID");
            assertNotNull(exc.getMessage(), "Exception message must not be null.");
            assertTrue(exc.getMessage().contains(idToFail), "Exception message must tell the ID that was input at the time of failure");
        }

        ItemDTO validLookupAfterError = new ItemDTO();
        String validItemId = "123abc";
        Amount validQuantity = new Amount(2.0);
        validLookupAfterError = itemRegistry.lookUpItem(validLookupAfterError, validItemId, validQuantity);
        assertEquals("123abc", validLookupAfterError.getItemId());
    }
}
