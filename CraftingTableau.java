
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class CraftingTableau extends JFrame {
    private final Inventaire inventaire;
    private final SystemdArtisanat systemdArtisanat;
    private final HashMap<Object, ImageIcon> imageMap;

    public CraftingTableau(Inventaire inventaire) {
        this.inventaire = inventaire;
        this.systemdArtisanat = new SystemdArtisanat();
        this.imageMap = ResourceTypes.createResourceImageMap(); // Récupérer la carte des images des ressources

        setTitle("Crafting Table");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panneau pour afficher toutes les recettes
        JPanel craftingPanel = new JPanel();
        craftingPanel.setLayout(new BoxLayout(craftingPanel, BoxLayout.Y_AXIS)); // Ajouter les recettes verticalement

        // Ajouter des recettes
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.ACIER, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.FILS, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.PLAQUES, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.CIRCUITS, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.BRIQUES, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.ACTUATEURS, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.CELLULES_ENERGETIQUES, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.NOYAU_MACHINE, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.CADRE_ROBOT, craftingPanel);

        // Ajouter le panneau des recettes à la fenêtre
        JScrollPane scrollPane = new JScrollPane(craftingPanel);
        add(scrollPane, BorderLayout.CENTER);

        // Ajouter le bouton pour afficher l'inventaire
        JButton showInventoryButton = new JButton("Afficher l'Inventaire");
        showInventoryButton.addActionListener(e -> new InventairePage(inventaire));
        add(showInventoryButton, BorderLayout.SOUTH);
    }

    private void ajouterRecette(Object resource, JPanel panel) {
        JPanel recettePanel = new JPanel();
        recettePanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        // Initialiser le nom de la ressource et la recette
        final String resourceName;
        String[] recipe = null;

        // Vérifier le type de ressource et récupérer son nom et sa recette
        if (resource instanceof ResourceTypes.RessourcesIntermediaires) {
            resourceName = ((ResourceTypes.RessourcesIntermediaires) resource).getName();
            recipe = ((ResourceTypes.RessourcesIntermediaires) resource).getRecipe();
        } else if (resource instanceof ResourceTypes.RessourcesAvancees) {
            resourceName = ((ResourceTypes.RessourcesAvancees) resource).getName();
            recipe = ((ResourceTypes.RessourcesAvancees) resource).getRecipe();
        } else {
            return; // Si ce n'est pas une ressource valide, on ne fait rien
        }

        // Ajouter le nom de la ressource finale
        JLabel resourceLabel = new JLabel("<html><b>" + resourceName + "</b></html>");
        recettePanel.add(resourceLabel);

        // Ajouter les ingrédients avec leurs quantités
        if (recipe != null) {
            for (String ingredientEntry : recipe) {
                // Diviser "quantité NomDeRessource" en parties
                String[] parts = ingredientEntry.trim().split(" ", 2);
                int quantity = 1; // Quantité par défaut
                String ingredientName = ingredientEntry; // Nom par défaut

                // Vérifier si une quantité est spécifiée
                if (parts.length == 2) {
                    try {
                        quantity = Integer.parseInt(parts[0]); // Convertir la quantité en entier
                        ingredientName = parts[1]; // Extraire le nom de la ressource
                    } catch (NumberFormatException e) {
                        ingredientName = ingredientEntry; // Si erreur, on garde l'entrée brute
                    }
                }

                Object ingredientObject = getResourceFromName(ingredientName);
                if (ingredientObject != null) {
                    // Créer un panneau vertical pour l'image et le nom
                    JPanel ingredientPanel = new JPanel();
                    ingredientPanel.setLayout(new BoxLayout(ingredientPanel, BoxLayout.Y_AXIS));

                    // Image de l'ingrédient
                    ImageIcon ingredientIcon = imageMap.get(ingredientObject);
                    ingredientIcon = new ImageIcon(ingredientIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)); // Redimensionner
                    JLabel ingredientImageLabel = new JLabel(ingredientIcon);

                    // Nom de l'ingrédient
                    JLabel ingredientNameLabel = new JLabel("<html><center>" + ingredientName + "</center></html>");
                    ingredientNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

                    // Quantité affichée devant l'image
                    JLabel quantityLabel = new JLabel(quantity + "x");
                    quantityLabel.setHorizontalAlignment(SwingConstants.CENTER);

                    // Ajouter les composants au panneau vertical
                    ingredientPanel.add(quantityLabel);        // Quantité au-dessus
                    ingredientPanel.add(ingredientImageLabel); // Image
                    ingredientPanel.add(ingredientNameLabel);  // Nom en dessous

                    // Ajouter l'ingrédient au panneau principal
                    recettePanel.add(ingredientPanel);
                }
            }
        }

        // Ajouter une flèche entre les ingrédients et le produit final
        JLabel arrowLabel = new JLabel("→");
        arrowLabel.setFont(new Font("Arial", Font.BOLD, 30));
        recettePanel.add(arrowLabel);

        // Ajouter l'image du produit final
        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));

        ImageIcon resourceIcon = imageMap.get(resource);
        resourceIcon = new ImageIcon(resourceIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)); // Redimensionner
        JLabel productImageLabel = new JLabel(resourceIcon);

        JLabel productNameLabel = new JLabel("<html><center>" + resourceName + "</center></html>");
        productNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

        productPanel.add(productImageLabel); // Image du produit final
        productPanel.add(productNameLabel);  // Nom du produit final

        recettePanel.add(productPanel);

        // Ajouter un bouton de crafting
        JButton craftButton = new JButton("Craft");
        craftButton.addActionListener(e -> {
            boolean success = systemdArtisanat.artisanat(resource, inventaire);
            if (success) {
                JOptionPane.showMessageDialog(
                        CraftingTableau.this,
                        resourceName + " fabriqué avec succès !",
                        "Succès",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        CraftingTableau.this,
                        "Échec : Pas assez de ressources !",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
        recettePanel.add(craftButton);

        // Ajouter la recette au panneau principal
        panel.add(recettePanel);
    }

    // Fonction pour récupérer une ressource à partir de son nom
    private Object getResourceFromName(String resourceName) {
        for (ResourceTypes.RessourcesDeBases resource : ResourceTypes.RessourcesDeBases.values()) {
            if (resource.getName().equals(resourceName)) {
                return resource;
            }
        }
        for (ResourceTypes.RessourcesIntermediaires resource : ResourceTypes.RessourcesIntermediaires.values()) {
            if (resource.getName().equals(resourceName)) {
                return resource;
            }
        }
        for (ResourceTypes.RessourcesAvancees resource : ResourceTypes.RessourcesAvancees.values()) {
            if (resource.getName().equals(resourceName)) {
                return resource;
            }
        }
        return null;
    }
}
