import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;

public class Jeu extends JPanel implements KeyListener {
    private Carte carte;
    private Joueur joueur;

    public Jeu(){
        this.carte = new Carte(20,20);
        this.joueur = new Joueur(20, 20);
        carte.ajouterObjet(joueur.getX(), joueur.getY(), joueur);
        setLayout(new BorderLayout());
        add(carte, BorderLayout.CENTER);
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(this);
       Inventaire inventaire = joueur.getInventaire();
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.MINERAI_DE_FER, 10);
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.CHARBON, 5);
        inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.ACIER, 3);
        inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.FILS,3);
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.OR,2);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int ancienX = joueur.getX();
        int ancienY = joueur.getY();
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                joueur.marcher(-1, 0, carte.getLignes(), carte.getCol());
                break;
            case KeyEvent.VK_DOWN:
                joueur.marcher(1, 0, carte.getLignes(), carte.getCol());
                break;
            case KeyEvent.VK_LEFT:
                joueur.marcher(0, -1, carte.getLignes(), carte.getCol());
                break;
            case KeyEvent.VK_RIGHT:
                joueur.marcher(0, 1, carte.getLignes(), carte.getCol());
                break;
            case KeyEvent.VK_E:
                ouvrirCraftingTable();
                break;
        }
        carte.ChangerPositionJoueur(ancienX, ancienY, joueur.getX(), joueur.getY(), joueur);
        carte.repaint();
    }
    private void ouvrirCraftingTable() {
            // Créez une instance de CraftingTableUI avec l'inventaire du joueur
            Inventaire inventaire = joueur.getInventaire(); // Assurez-vous que Joueur a un inventaire
            CraftingTableUI craftingTableUI = new CraftingTableUI(inventaire);
            craftingTableUI.setVisible(true);
}

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }




    public static void main(String[] args){
    

        // Créez la fenêtre principale
        JFrame frame = new JFrame("Jeu Ressources");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);

        // Ajouter le jeu dans la fenêtre principale
        Jeu jeu = new Jeu();
        frame.add(jeu);
        frame.setVisible(true);
        

    }
}

