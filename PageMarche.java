import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.Map;

public class PageMarche extends JFrame {
    private Marche marche;

    public PageMarche(Marche marche, Jeu jeu, Joueur joueur, Carte carte) {
        this.marche = marche;
    
        setTitle("Marche");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                jeu.requestFocusInWindow();
            }
        });
        for (Map.Entry<Object, Integer> entry : marche.getPrixArticles().entrySet()) {
            Object ressource = entry.getKey();
            int prix = entry.getValue();
            JButton boutonVendre = new JButton("Vendre " + ressource + " (" + prix + " or)");
            boutonVendre.addActionListener(e -> marche.vendreArticle(ressource, 1));
            add(boutonVendre);
        }
        
        JButton boutonAcheterRecolteuse = new JButton("Acheter Recolteuse (50 or)");
        boutonAcheterRecolteuse.addActionListener(e -> {
        int prix = 50;
        if (joueur.getInventaire().contientArticle(ResourceTypes.RessourcesDeBases.OR, prix)) {
            joueur.getInventaire().supprimer(ResourceTypes.RessourcesDeBases.OR, prix);
            carte.ajouterRecolteuse(joueur.getX()+1, joueur.getY()+1);
            System.out.println("Recolteuse achetée et placée sur la carte.");
        } else {
            System.out.println("Vous n'avez pas assez d'or pour acheter une Recolteuse.");
        }
        });
        add(boutonAcheterRecolteuse);
        setVisible(true);
    }

    
    
}
