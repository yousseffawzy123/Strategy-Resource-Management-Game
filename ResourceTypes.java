import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class ResourceTypes {

    // Enum for Core Resources
    public enum RessourcesDeBases {
        MINERAI_DE_FER("Minerai de fer", "Images/Ironeore.png"),
        CHARBON("Charbon", "Images/Coal.png"),
        OR("Or", "Images/Gold.png"),
        BOIS("Bois", "Images/wood.png"),
        MINERAI_DE_CUIVRE("Minerai de cuivre", "Images/Copper.png"),
        PIERRE("Pierre", "Images/Stone.png");

        private final String name;
        private final String imagePath;

        RessourcesDeBases(String name, String imagePath) {
            this.name = name;
            this.imagePath = imagePath;
        }

        public String getName() {
            return name;
        }

        public String getImagePath() {
            return imagePath;
        }
    }

    // Enum for Intermediate Resources
    public enum RessourcesIntermediaires {
        ACIER("Acier", "Images/Steel.png", "Minerai de fer + Charbon"),
        FILS("Fils", "Images/Wires.png", "Minerai de cuivre"),
        PLAQUES("Plaques", "Images/Plates.png", "Acier"),
        CIRCUITS("Circuits", "Images/Circuits.png", "Fils + Or"),
        BRIQUES("Briques", "Images/Bricks.png", "Pierre + Charbon");

        private final String name;
        private final String imagePath;
        private final String recipe;

        RessourcesIntermediaires(String name, String imagePath, String recipe) {
            this.name = name;
            this.imagePath = imagePath;
            this.recipe = recipe;
        }

        public String getName() {
            return name;
        }

        public String getImagePath() {
            return imagePath;
        }

        public String getRecipe() {
            return recipe;
        }
    }
        // Enum for Advanced Resources
    public enum RessourcesAvancees {
        ACTUATEURS("Actuateurs", "Images/Actuators.png", "Plaques + Circuits"),
        CELLULES_ENERGETIQUES("Cellules énergétiques", "Images/EnergyCells.png", "Or + Fils + Charbon"),
        NOYAU_MACHINE("Noyau de machine", "Images/MachineCore.png", "Circuits + Plaques "),
        CADRE_ROBOT("Cadre de robot", "Images/RobotFrame.png", "Plaques + Briques");

        private final String name;
        private final String imagePath;
        private final String recipe;

        RessourcesAvancees(String name, String imagePath, String recipe) {
            this.name = name;
            this.imagePath = imagePath;
            this.recipe = recipe;
        }

        public String getName() {
            return name;
        }

        public String getImagePath() {
            return imagePath;
        }

        public String getRecipe() {
            return recipe;
        }
    }
    

   // Create a HashMap to store resources and their associated images
    public static HashMap<Object, ImageIcon> createResourceImageMap() {
        HashMap<Object, ImageIcon> resourceImageMap = new HashMap<>();

        // Adding each RessourcesDeBase to the map
        for (RessourcesDeBases resource : RessourcesDeBases.values()) {
            ImageIcon icon = new ImageIcon(resource.getImagePath());
            resourceImageMap.put(resource, icon);
        }

        // Adding each RessourcesIntermediaires to the map
        for (RessourcesIntermediaires resource : RessourcesIntermediaires.values()) {
            ImageIcon icon = new ImageIcon(resource.getImagePath());
            resourceImageMap.put(resource, icon);
        }

        // Adding each RessourcesAvancees to the map
        for (RessourcesAvancees resource : RessourcesAvancees.values()) {
            ImageIcon icon = new ImageIcon(resource.getImagePath());
            resourceImageMap.put(resource, icon);
        }

        return resourceImageMap;
    }
}
