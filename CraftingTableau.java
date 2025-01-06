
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
        this.imageMap = ResourceTypes.createResourceImageMap();

        setTitle("Crafting Table");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel craftingPanel = new JPanel();
        craftingPanel.setLayout(new BoxLayout(craftingPanel, BoxLayout.Y_AXIS));
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.ACIER, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.FILS, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.PLAQUES, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesIntermediaires.CIRCUITS, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.MOTEUR, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.BATTERIE, craftingPanel);
        ajouterRecette(ResourceTypes.RessourcesAvancees.NOYAU_MACHINE, craftingPanel);
        JScrollPane scrollPane = new JScrollPane(craftingPanel);
        add(scrollPane, BorderLayout.CENTER);
        JButton showInventoryButton = new JButton("Afficher Inventaire");
        showInventoryButton.addActionListener(e -> new InventairePage(inventaire));
        add(showInventoryButton, BorderLayout.SOUTH);
    }

    private void ajouterRecette(Object resource, JPanel panel) {
        JPanel recettePanel = new JPanel();
        recettePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        final String resourceName;
        String[] recipe = null;
        if (resource instanceof ResourceTypes.RessourcesIntermediaires) {
            resourceName = ((ResourceTypes.RessourcesIntermediaires) resource).getName();
            recipe = ((ResourceTypes.RessourcesIntermediaires) resource).getRecipe();
        } else if (resource instanceof ResourceTypes.RessourcesAvancees) {
            resourceName = ((ResourceTypes.RessourcesAvancees) resource).getName();
            recipe = ((ResourceTypes.RessourcesAvancees) resource).getRecipe();
        } else {
            return;
        }
        JLabel resourceLabel = new JLabel("<html><b>" + resourceName + "</b></html>");
        recettePanel.add(resourceLabel);
        if (recipe != null) {
            for (String ingredientEntry : recipe) {
                String[] parts = ingredientEntry.trim().split(" ", 2);
                int quantity = 1;
                String ingredientName = ingredientEntry;

                if (parts.length == 2) {
                    try {
                        quantity = Integer.parseInt(parts[0]);
                        ingredientName = parts[1];
                    } catch (NumberFormatException e) {
                        ingredientName = ingredientEntry;
                    }
                }
                Object ingredientObject = getResourceFromName(ingredientName);
                if (ingredientObject != null) {
                    JPanel ingredientPanel = new JPanel();
                    ingredientPanel.setLayout(new BoxLayout(ingredientPanel, BoxLayout.Y_AXIS));
                    ImageIcon ingredientIcon = imageMap.get(ingredientObject);
                    ingredientIcon = new ImageIcon(ingredientIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
                    JLabel ingredientImageLabel = new JLabel(ingredientIcon);
                    JLabel ingredientNameLabel = new JLabel("<html><center>" + ingredientName + "</center></html>");
                    ingredientNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    JLabel quantityLabel = new JLabel(quantity + "x");
                    quantityLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    ingredientPanel.add(quantityLabel);
                    ingredientPanel.add(ingredientImageLabel);
                    ingredientPanel.add(ingredientNameLabel);
                    recettePanel.add(ingredientPanel);
                }
            }
        }
        JLabel arrowLabel = new JLabel("→");
        arrowLabel.setFont(new Font("Arial", Font.BOLD, 30));
        recettePanel.add(arrowLabel);
        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        ImageIcon resourceIcon = imageMap.get(resource);
        resourceIcon = new ImageIcon(resourceIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        JLabel productImageLabel = new JLabel(resourceIcon);
        JLabel productNameLabel = new JLabel("<html><center>" + resourceName + "</center></html>");
        productNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        productPanel.add(productImageLabel);
        productPanel.add(productNameLabel);
        recettePanel.add(productPanel);
        JButton craftButton = new JButton("Craft");
        craftButton.addActionListener(e -> {
            boolean success = systemdArtisanat.artisanat(resource, inventaire);
            if (success) {
                JOptionPane.showMessageDialog(
                        CraftingTableau.this,
                        resourceName + " fabrique avec succes",
                        "Succes",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        CraftingTableau.this,
                        "Pas assez de ressources",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
        recettePanel.add(craftButton);
        panel.add(recettePanel);
    }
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
