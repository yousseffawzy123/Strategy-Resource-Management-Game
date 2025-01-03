import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class InventairePage extends JFrame {
    private Inventaire inventaire;
    private JTextArea inventoryTextArea;

    public InventairePage(Inventaire inventaire) {
        this.inventaire = inventaire;

        // Configurer la fenêtre
        setTitle("Inventaire");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Créer un JTextArea pour afficher l'inventaire
        inventoryTextArea = new JTextArea(10, 30);  // 10 lignes et 30 colonnes
        inventoryTextArea.setEditable(false);  // L'utilisateur ne peut pas modifier ce texte
        inventoryTextArea.setFont(new Font("Monospaced", Font.PLAIN, 12));  // Choisir une police monospacée

        // Ajouter le JTextArea à un JScrollPane pour permettre le défilement
        JScrollPane scrollPane = new JScrollPane(inventoryTextArea);
        
        // Ajouter le JScrollPane à la fenêtre
        add(scrollPane, BorderLayout.CENTER);

        // Afficher l'inventaire
        afficherInventaire();

        // Afficher la fenêtre
        setVisible(true);
    }

    // Méthode pour afficher ou mettre à jour l'inventaire dans le JTextArea
    public void afficherInventaire() {
        inventoryTextArea.setText("");  // Effacer le texte existant

        if (inventaire.obtenirArticle().isEmpty()) {
            inventoryTextArea.append("L'inventaire est vide.\n");
        } else {
            // Afficher chaque ressource de l'inventaire dans le JTextArea
            for (Map.Entry<Object, Integer> entry : inventaire.obtenirArticle().entrySet()) {
                inventoryTextArea.append(entry.getKey().toString() + " : " + entry.getValue() + "\n");
            }
        }
    }
}
