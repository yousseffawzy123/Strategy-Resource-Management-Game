import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ResourceManagementGame {

    public static void main(String[] args) {
        // Example game loop to test crafting

        Inventaire inventaire = new Inventaire();

        // Add initial resources to inventory
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.MINERAI_DE_FER, 10);
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.CHARBON, 5);
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.MINERAI_DE_CUIVRE, 5);
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.OR, 3);

        // Test crafting system
        SystemdArtisanat systemDArtisanat = new SystemdArtisanat();

        // Manually craft Acier (Steel)
        boolean acierFabrique = systemDArtisanat.artisanat(
            ResourceTypes.RessourcesIntermediaires.ACIER,
            inventaire
        );
        if (acierFabrique) {
            System.out.println("acier fabrique avec succes");
        }

        // Manually craft Circuits
        boolean circuitsFabriques = systemDArtisanat.artisanat(
            ResourceTypes.RessourcesIntermediaires.CIRCUITS,
            inventaire
        );
        if (circuitsFabriques) {
            System.out.println("circuits fabriques avec succes");
        }

        // Check inventory contents
        inventaire.printInventory();
    }
}