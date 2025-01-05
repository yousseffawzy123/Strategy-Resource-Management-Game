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
        carte.genererRessourcesAleatoires(10);
        
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int ancienX = joueur.getX();
        int ancienY = joueur.getY();
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                joueur.marcher(-1, 0, carte.getLignes(), carte.getCol(), carte.getGrille());
                break;
            case KeyEvent.VK_DOWN:
                joueur.marcher(1, 0, carte.getLignes(), carte.getCol(), carte.getGrille());
                break;
            case KeyEvent.VK_LEFT:
                joueur.marcher(0, -1, carte.getLignes(), carte.getCol(), carte.getGrille());
                break;
            case KeyEvent.VK_RIGHT:
                joueur.marcher(0, 1, carte.getLignes(), carte.getCol(), carte.getGrille());
                break;
            case KeyEvent.VK_E:
                ouvrirCraftingTable();
                break;
            case KeyEvent.VK_SHIFT:
                ramasserRessource();
                break;
        }
        carte.ChangerPositionJoueur(ancienX, ancienY, joueur.getX(), joueur.getY(), joueur);
        carte.repaint();
    }
    private void ouvrirCraftingTable() {
            Inventaire inventaire = joueur.getInventaire();
            CraftingTableau craftingTableau = new CraftingTableau(inventaire);
            craftingTableau.setVisible(true);
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }




    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        PageDeDepart pagedeDerpart = new PageDeDepart();
        pagedeDerpart.setVisible(true);
    });
    }

    private void ramasserRessource() {
        int x = joueur.getX();
        int y = joueur.getY();
        Object[][] grille = carte.getGrille();
        Inventaire inventaire = joueur.getInventaire();
    
        // Check the cell above
        if (x > 0 && grille[x - 1][y] instanceof ResourceTypes.RessourcesDeBases ressourceHaut) {
            inventaire.ajouterarticle(ressourceHaut, 1);
            grille[x - 1][y] = null;
            System.out.println("Ressource ramassée : " + ressourceHaut.getName());
            return;
        }
        if (x < carte.getLignes() - 1 && grille[x + 1][y] instanceof ResourceTypes.RessourcesDeBases ressourceBas) {
            inventaire.ajouterarticle(ressourceBas, 1);
            grille[x + 1][y] = null;
            System.out.println("Ressource ramassée : " + ressourceBas.getName());
            return;
        }
        if (y > 0 && grille[x][y - 1] instanceof ResourceTypes.RessourcesDeBases ressourceGauche) {
            inventaire.ajouterarticle(ressourceGauche, 1);
            grille[x][y - 1] = null;
            System.out.println("Ressource ramassée : " + ressourceGauche.getName());
            return;
        }

        if (y < carte.getCol() - 1 && grille[x][y + 1] instanceof ResourceTypes.RessourcesDeBases ressourceDroite) {
            inventaire.ajouterarticle(ressourceDroite, 1);
            grille[x][y + 1] = null;
            System.out.println("Ressource ramassée : " + ressourceDroite.getName());
            return;
        }
        System.out.println("Aucune ressource proche à ramasser.");
    }
    

}


