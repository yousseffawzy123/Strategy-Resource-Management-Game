import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CraftingTableau extends JFrame {
    private Inventaire inventaire;
    private SystemdArtisanat systemdArtisanat;

    public CraftingTableau (Inventaire inventaire) {
        this.inventaire = inventaire;
        this.systemdArtisanat = new SystemdArtisanat();

        setTitle("Crafting Table");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Layout pour les boutons de crafting
        setLayout(new BorderLayout());
        JPanel craftingPanel = new JPanel(new GridLayout(0, 1));

        // Ajouter des boutons pour chaque recette
        ajouterBoutonCrafting("Fabriquer Acier", ResourceTypes.RessourcesIntermediaires.ACIER,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Fils", ResourceTypes.RessourcesIntermediaires.FILS,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Circuits", ResourceTypes.RessourcesIntermediaires.CIRCUITS,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Plaques", ResourceTypes.RessourcesIntermediaires.PLAQUES,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Actuateurs", ResourceTypes.RessourcesAvancees.ACTUATEURS,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Cellules énergétiques", ResourceTypes.RessourcesAvancees.CELLULES_ENERGETIQUES,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Noyau de Machine", ResourceTypes.RessourcesAvancees.NOYAU_MACHINE,craftingPanel);
        ajouterBoutonCrafting("Fabriquer Cadre Robot", ResourceTypes.RessourcesAvancees.CADRE_ROBOT,craftingPanel);

        add(craftingPanel, BorderLayout.CENTER);

        JButton showInventoryButton = new JButton("Afficher l'Inventaire");
        showInventoryButton.addActionListener(e -> {
          new InventairePage(inventaire);
    });
        add(showInventoryButton, BorderLayout.SOUTH);
    }

    private void ajouterBoutonCrafting(String texte, Object resource,JPanel panel) {
        JButton bouton = new JButton(texte);
        bouton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean succes = systemdArtisanat.artisanat(resource, inventaire);
                if (succes) {
                    JOptionPane.showMessageDialog(
                        CraftingTableau.this,
                        texte + " fabriqué avec succès !",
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
            }
        });
       panel.add(bouton);
    }
}
