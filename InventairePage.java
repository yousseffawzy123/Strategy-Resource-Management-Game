import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class InventairePage extends JFrame {
    private Inventaire inventaire;
    private JPanel inventoryPanel;

    public InventairePage(Inventaire inventaire) {
        this.inventaire = inventaire;
        setTitle("Inventaire");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new BoxLayout(inventoryPanel, BoxLayout.Y_AXIS));
        inventoryPanel.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(inventoryPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);
        afficherInventaire();
        setVisible(true);
    }

    public void afficherInventaire() {
        inventoryPanel.removeAll();

        if (inventaire.obtenirArticle().isEmpty()) {
            JLabel emptyLabel = new JLabel("L'inventaire est vide.");
            emptyLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            inventoryPanel.add(emptyLabel);
        } else {
            Map<Object, ImageIcon> resourceImageMap = ResourceTypes.createResourceImageMap();
            for (Map.Entry<Object, Integer> entry : inventaire.obtenirArticle().entrySet()) {
                Object resource = entry.getKey();
                int quantity = entry.getValue();

                JPanel resourcePanel = new JPanel();
                resourcePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
                resourcePanel.setBackground(Color.WHITE);
                ImageIcon icon = resourceImageMap.get(resource);
                Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
                JLabel textLabel = new JLabel(resource.toString() + " : " + quantity);
                textLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                resourcePanel.add(imageLabel);
                resourcePanel.add(textLabel);
                inventoryPanel.add(resourcePanel);
            }
        }
        inventoryPanel.revalidate();
        inventoryPanel.repaint();
    }
}
