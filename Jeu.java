import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Jeu extends JPanel implements KeyListener {
    private Carte carte;
    private Joueur joueur;
    private Recolteuse recolteuse; // Ajout de la récolteuse
    private Map<Point, Object> carteDesRessources;

    public Jeu() {
        this.joueur = new Joueur(20, 20);
        this.carte = new Carte(20, 20, joueur);
        this.recolteuse = new Recolteuse(5, 5);  // Création de la récolteuse avec un emplacement de départ
        carte.ajouterObjet(joueur.getX(), joueur.getY(), joueur);
        setLayout(new BorderLayout());
        add(carte, BorderLayout.CENTER);
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(this);
        
        carte.genererRessourcesAleatoires(8); 
        

        
        this.carteDesRessources = new HashMap<>();
        ajouterRessourceSurCarte(new Point(5, 5), ResourceTypes.RessourcesDeBases.BOIS);
        ajouterRessourceSurCarte(new Point(6, 5), ResourceTypes.RessourcesDeBases.PIERRE);
        ajouterRessourceSurCarte(new Point(5, 6), ResourceTypes.RessourcesDeBases.BOIS);
         recolteuse.startRecolteAutomatique(carteDesRessources);

        // Timer pour récolter les ressources automatiquement toutes les secondes
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recolteuse.recolterAutomatiquement(carteDesRessources);
            }
        });
        timer.start();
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

    private void ajouterRessourceSurCarte(Point point, Object ressource) {
        carteDesRessources.put(point, ressource);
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
    
        // Vérification des ressources autour du joueur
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
