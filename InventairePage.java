import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class InventairePage extends JFrame {
    private Inventaire inventaire;
    private JPanel inventoryPanel;

    public InventairePage(Inventaire inventaire) {
        this.inventaire = inventaire;

        // Configurer la fenêtre
        setTitle("Inventaire");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Créer un JPanel pour afficher les ressources avec leur image
        inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new BoxLayout(inventoryPanel, BoxLayout.Y_AXIS));
        inventoryPanel.setBackground(Color.WHITE); // Couleur de fond blanche

        // Ajouter le JPanel à un JScrollPane pour permettre le défilement
        JScrollPane scrollPane = new JScrollPane(inventoryPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Ajouter le JScrollPane à la fenêtre
        add(scrollPane, BorderLayout.CENTER);

        // Afficher l'inventaire
        afficherInventaire();

        // Afficher la fenêtre
        setVisible(true);
    }

    // Méthode pour afficher ou mettre à jour l'inventaire dans le JPanel
    public void afficherInventaire() {
        inventoryPanel.removeAll(); // Effacer le contenu existant

        if (inventaire.obtenirArticle().isEmpty()) {
            JLabel emptyLabel = new JLabel("L'inventaire est vide.");
            emptyLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            inventoryPanel.add(emptyLabel);
        } else {
            // Récupérer la map des images des ressources
            Map<Object, ImageIcon> resourceImageMap = ResourceTypes.createResourceImageMap();

            // Afficher chaque ressource de l'inventaire avec son image
            for (Map.Entry<Object, Integer> entry : inventaire.obtenirArticle().entrySet()) {
                Object resource = entry.getKey();
                int quantity = entry.getValue();

                JPanel resourcePanel = new JPanel();
                resourcePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
                resourcePanel.setBackground(Color.WHITE);

                // Récupérer l'image associée à la ressource
                ImageIcon icon = resourceImageMap.get(resource);
                if (icon == null) {
                    icon = new ImageIcon("Images/default.jpeg"); // Image par défaut si l'image est introuvable
                }

                // Redimensionner l'image pour qu'elle ait une taille cohérente
                Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));

                // Ajouter le nom et la quantité de la ressource
                JLabel textLabel = new JLabel(resource.toString() + " : " + quantity);
                textLabel.setFont(new Font("Arial", Font.PLAIN, 16));

                // Ajouter l'image et le texte au JPanel
                resourcePanel.add(imageLabel);
                resourcePanel.add(textLabel);

                // Ajouter le JPanel au panneau principal
                inventoryPanel.add(resourcePanel);
            }
        }

        inventoryPanel.revalidate();
        inventoryPanel.repaint();
    }
}
