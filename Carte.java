import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Map;
import java.util.Random;

public class Carte extends JPanel {
    private int lignes;
    private int col;
    private Object[][] grille;
    private Image fond_ecran;
    private Joueur joueur;

    // Constructeur de la carte
    public Carte(int lignes, int col, Joueur joueur) {
        this.lignes = lignes;
        this.col = col;
        this.grille = new Object[lignes][col];
        this.fond_ecran = new ImageIcon("Images/carte.jpg").getImage();
        regenererResources(10, 5);  // Régénère des ressources toutes les 10 secondes
        this.joueur = joueur;

<<<<<<< HEAD
    public Carte(int lignes, int col) {
    this.lignes = lignes;
    this.col = col;
    this.grille = new Object[lignes][col];
    this.fond_ecran = new ImageIcon("Images/carte.jpg").getImage();
    regenererResources(10, 5);
=======
        // Exemple d'ajout d'une récolteuse à la position (5, 5)
        ajouterRecolteuse(5, 5, new Recolteuse(5, 5));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int x = e.getY() / (getHeight() / lignes);
                int y = e.getX() / (getWidth() / col);

                if (grille[x][y] instanceof Recolteuse recolteuse) {
                    recolteuse.afficherInventaire(recolteuse,joueur);  // Affiche l'inventaire de la récolteuse
                }
            }
        });
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64
    }

    // Méthode pour redessiner la carte
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fond_ecran != null) {
            g.drawImage(fond_ecran, 0, 0, getWidth(), getHeight(), this);
        }

        int largeur_cell = getWidth() / col;
        int longueur_cell = getHeight() / lignes;

        // Affichage des objets sur la grille
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < col; j++) {
                Object cellContent = grille[i][j];

                if (cellContent instanceof ResourceTypes.RessourcesDeBases ressource) {
                    ImageIcon icon = new ImageIcon(ressource.getImagePath());
                    g.drawImage(icon.getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                }
                else if (cellContent instanceof Joueur joueur) {
                    g.drawImage(joueur.getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                }
                else if (cellContent instanceof Recolteuse recolteuse) {
                    g.drawImage(recolteuse.getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                }
            }
        }
    }

    // Méthode pour changer la position du joueur
    public void ChangerPositionJoueur(int ancienX, int ancienY, int nouveauX, int nouveauY, Joueur joueur) {
        grille[ancienX][ancienY] = null;
        grille[nouveauX][nouveauY] = joueur;
    }

    // Méthode pour régénérer des ressources sur la carte
    public void regenererResources(int intervale, int nb_resources) {
        Timer timer = new Timer(intervale * 1000, e -> genererRessourcesAleatoires(nb_resources));
        timer.start(); 
    }

    // Méthode pour générer des ressources aléatoires
    public void genererRessourcesAleatoires(int nombreDeRessources) {
        Random random = new Random();
        ResourceTypes.RessourcesDeBases[] ressources = ResourceTypes.RessourcesDeBases.values();
    
        int ressourcesPlacees = 0;
    
        while (ressourcesPlacees < nombreDeRessources) {
            int x = random.nextInt(lignes);
            int y = random.nextInt(col);
            if (grille[x][y] == null) {
                ResourceTypes.RessourcesDeBases ressource = ressources[random.nextInt(ressources.length)];
                grille[x][y] = ressource;
                ressourcesPlacees++;
            }
        }
    }

    // Méthode pour ajouter un objet à une position spécifique
    public void ajouterObjet(int x, int y, Object objet) {
        if (x >= 0 && x < this.lignes && y >= 0 && y < this.col) {
            grille[x][y] = objet;
        }
<<<<<<< HEAD
        int largeur_cell = getWidth() / col;
        int longueur_cell = getHeight() / lignes;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < col; j++) {
                Object cellContent = grille[i][j];
                if (cellContent instanceof ResourceTypes.RessourcesDeBases ressource) {
                    ImageIcon icon = new ImageIcon(ressource.getImagePath());
                    g.drawImage(icon.getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                } else if (cellContent instanceof Joueur joueur) {
                    g.drawImage(joueur.getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                } else if (cellContent instanceof Recolteuse recolteuse) {
                g.drawImage(recolteuse.getImage().getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                }
            }
=======
    }

    // Méthode pour ajouter une récolteuse à une position
    public void ajouterRecolteuse(int x, int y, Recolteuse recolteuse) {
        if (x >= 0 && x < this.lignes && y >= 0 && y < this.col) {
            grille[x][y] = recolteuse;
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64
        }
    }

    // Accesseurs
    public int getLignes() {
        return lignes;
    }

    public int getCol() {
        return col;
    }

    public Object[][] getGrille() {
        return grille;
    }
}
<<<<<<< HEAD


    public void ChangerPositionJoueur(int ancienX, int ancienY, int nouveauX, int nouveauY, Joueur joueur){
        grille[ancienX][ancienY] = null;
        grille[nouveauX][nouveauY] = joueur;
    }

    public void regenererResources(int intervale, int nb_resources) {
        Timer timer = new Timer(intervale * 1000, e -> genererRessourcesAleatoires(nb_resources));
        timer.start(); 
    }

    public void ajouterRecolteuse(int x, int y) {
        if (grille[x][y] == null) {
            grille[x][y] = new Recolteuse(x, y, this);
            repaint();
        }
    }
    
}
=======
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64
