import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ResourceManagementGame {

    public static void main(String[] args) {
        // Example game loop to test crafting

        Inventory inventory = new Inventory();

        // Add initial resources to inventory
        inventory.addItem(ResourceTypes.CoreResource.MINERAI_DE_FER, 10);
        inventory.addItem(ResourceTypes.CoreResource.CHARBON, 5);
        inventory.addItem(ResourceTypes.CoreResource.MINERAI_DE_CUIVRE, 5);
        inventory.addItem(ResourceTypes.CoreResource.OR, 3);

        // Test crafting system
        CraftingSystem craftingSystem = new CraftingSystem();

        // Manually craft Acier (Steel)
        boolean craftedAcier = craftingSystem.craft(
            ResourceTypes.IntermediateResource.ACIER,
            inventory
        );
        if (craftedAcier) {
            System.out.println("Successfully crafted Acier (Steel)!");
        }

        // Manually craft Circuits
        boolean craftedCircuits = craftingSystem.craft(
            ResourceTypes.IntermediateResource.CIRCUITS,
            inventory
        );
        if (craftedCircuits) {
            System.out.println("Successfully crafted Circuits!");
        }

        // Check inventory contents
        inventory.printInventory();
    }
}