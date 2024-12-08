package testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import utilities.Inventory;
import utilities.Unit;

import javax.swing.DefaultListModel;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    @BeforeEach
    public void setUp() {
        Inventory.items.clear(); // Clear the inventory map before each test
        Inventory.items.put("SUGAR", new Inventory.Element("SUGAR", 2.0, Unit.CUP));
        Inventory.items.put("FLOUR", new Inventory.Element("FLOUR", 5.0, Unit.GRAM));
    }
    
    @Test
    public void testElementGetName() {
        Inventory.Element sugar = Inventory.items.get("SUGAR");
        assertNotNull(sugar, "The element SUGAR should exist in the inventory.");
        assertEquals("SUGAR", sugar.getName(), "The getName method should return the correct name.");
    }


    @Test
    public void testGetAmount() {
        assertEquals(2.0, Inventory.getAmount("SUGAR"), "Should return the correct amount for SUGAR.");
        assertEquals(5.0, Inventory.getAmount("FLOUR"), "Should return the correct amount for FLOUR.");
        assertEquals(-1.0, Inventory.getAmount("SALT"), "Should return -1.0 for non-existent item.");
    }

    @Test
    public void testGetUnit() {
        assertEquals(Unit.CUP, Inventory.getUnit("SUGAR"), "Should return the correct unit for SUGAR.");
        assertEquals(Unit.GRAM, Inventory.getUnit("FLOUR"), "Should return the correct unit for FLOUR.");
        assertNull(Inventory.getUnit("SALT"), "Should return null for non-existent item.");
    }

    @Test
    public void testLoadIntoMap() {
        Inventory.items.clear(); // Clear the inventory for fresh test
        @SuppressWarnings("unused")
        DefaultListModel<Inventory.Element> model = new DefaultListModel<>();

        // Simulate loading directly into the map
        Inventory.items.put("HONEY", new Inventory.Element("HONEY", 3.0, Unit.FLUID_OUNCE));
        Inventory.items.put("BUTTER", new Inventory.Element("BUTTER", 1.0, Unit.POUND));

        assertEquals(2, Inventory.items.size(), "Should load all items into the map.");
        assertTrue(Inventory.items.containsKey("HONEY"), "Map should contain HONEY.");
        assertTrue(Inventory.items.containsKey("BUTTER"), "Map should contain BUTTER.");
    }

    @Test
    public void testElementToString() {
        Inventory.Element sugar = new Inventory.Element("SUGAR", 2.0, Unit.CUP);
        assertEquals("SUGAR: 2.0 CUP", sugar.toString(), "toString should return the correct representation.");
    }

    @Test
    public void testElementSetters() {
        Inventory.Element flour = new Inventory.Element("FLOUR", 5.0, Unit.GRAM);
        flour.setValue(10.0);
        flour.setUnit(Unit.POUND);

        assertEquals(10.0, flour.getValue(), "Set value should update the element's value.");
        assertEquals(Unit.POUND, flour.getUnit(), "Set unit should update the element's unit.");
    }

    @Test
    public void testAddToDefaultListModel() {
        DefaultListModel<Inventory.Element> model = new DefaultListModel<>();
        Inventory.Element salt = new Inventory.Element("SALT", 1.0, Unit.TEASPOONS);
        model.addElement(salt);

        assertEquals(1, model.size(), "DefaultListModel should have one element.");
        assertEquals(salt, model.get(0), "The first element should be the added salt.");
    }
}
