class SystemdArtisanat {

    public boolean artisanat(Object resource, Inventory inventory) {
        if (resource == ResourceTypes.IntermediateResource.ACIER) {
            // Recipe: Minerai de fer + Charbon
            if (inventory.hasItem(ResourceTypes.CoreResource.MINERAI_DE_FER, 2) &&
                inventory.hasItem(ResourceTypes.CoreResource.CHARBON, 1)) {

                inventory.removeItem(ResourceTypes.CoreResource.MINERAI_DE_FER, 2);
                inventory.removeItem(ResourceTypes.CoreResource.CHARBON, 1);
                inventory.addItem(ResourceTypes.IntermediateResource.ACIER, 1);
                return true;
            }
        } else if (resource == ResourceTypes.IntermediateResource.FILS) {
            // Recipe: Minerai de cuivre (Copper Ore)
            if (inventory.hasItem(ResourceTypes.CoreResource.MINERAI_DE_CUIVRE, 1)) {
                inventory.removeItem(ResourceTypes.CoreResource.MINERAI_DE_CUIVRE, 1);
                inventory.addItem(ResourceTypes.IntermediateResource.FILS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.IntermediateResource.CIRCUITS) {
            // Recipe: Fils (Wires) + Or (Gold)
            if (inventory.hasItem(ResourceTypes.IntermediateResource.FILS, 2) &&
                inventory.hasItem(ResourceTypes.CoreResource.OR, 1)) {

                inventory.removeItem(ResourceTypes.IntermediateResource.FILS, 2);
                inventory.removeItem(ResourceTypes.CoreResource.OR, 1);
                inventory.addItem(ResourceTypes.IntermediateResource.CIRCUITS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.IntermediateResource.PLAQUES) {
            // Recipe: Acier (Steel)
            if (inventory.hasItem(ResourceTypes.IntermediateResource.ACIER, 1)) {
                inventory.removeItem(ResourceTypes.IntermediateResource.ACIER, 1);
                inventory.addItem(ResourceTypes.IntermediateResource.PLAQUES, 1);
                return true;
            }
        } else if (resource == ResourceTypes.AdvancedResource.ACTUATEURS) {
            // Recipe: 2 Steel Plates + 1 Circuit
            if (inventory.hasItem(ResourceTypes.IntermediateResource.PLAQUES, 2) &&
                inventory.hasItem(ResourceTypes.IntermediateResource.CIRCUITS, 1)) {

                inventory.removeItem(ResourceTypes.IntermediateResource.PLAQUES, 2);
                inventory.removeItem(ResourceTypes.IntermediateResource.CIRCUITS, 1);
                inventory.addItem(ResourceTypes.AdvancedResource.ACTUATEURS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.AdvancedResource.CELLULES_ENERGETIQUES) {
            // Recipe: 2 Gold + 2 Wires + 1 Coal
            if (inventory.hasItem(ResourceTypes.CoreResource.OR, 2) &&
                inventory.hasItem(ResourceTypes.IntermediateResource.FILS, 2) &&
                inventory.hasItem(ResourceTypes.CoreResource.CHARBON, 1)) {

                inventory.removeItem(ResourceTypes.CoreResource.OR, 2);
                inventory.removeItem(ResourceTypes.IntermediateResource.FILS, 2);
                inventory.removeItem(ResourceTypes.CoreResource.CHARBON, 1);
                inventory.addItem(ResourceTypes.AdvancedResource.CELLULES_ENERGETIQUES, 1);
                return true;
            }
        } else if (resource == ResourceTypes.AdvancedResource.NOYAU_MACHINE) {
            // Recipe: 3 Circuits + 2 Steel Plates
            if (inventory.hasItem(ResourceTypes.IntermediateResource.CIRCUITS, 3) &&
                inventory.hasItem(ResourceTypes.IntermediateResource.PLAQUES, 2)) {

                inventory.removeItem(ResourceTypes.IntermediateResource.CIRCUITS, 3);
                inventory.removeItem(ResourceTypes.IntermediateResource.PLAQUES, 2);
                inventory.addItem(ResourceTypes.AdvancedResource.NOYAU_MACHINE, 1);
                return true;
            }
        } else if (resource == ResourceTypes.AdvancedResource.CADRE_ROBOT) {
            // Recipe: 4 Steel Plates + 2 Bricks
            if (inventory.hasItem(ResourceTypes.IntermediateResource.PLAQUES, 4) &&
                inventory.hasItem(ResourceTypes.IntermediateResource.BRIQUES, 2)) {

                inventory.removeItem(ResourceTypes.IntermediateResource.PLAQUES, 4);
                inventory.removeItem(ResourceTypes.IntermediateResource.BRIQUES, 2);
                inventory.addItem(ResourceTypes.AdvancedResource.CADRE_ROBOT, 1);
                return true;
            }
        }

        // If no valid recipe is matched, crafting fails
        System.out.println("l'artisanat a echoue:pas assez de ressources ou recette invalide");
        return false;
    }
}
