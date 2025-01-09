import java.awt.*;
import javax.swing.*;
import java.util.Random;


public class Carte extends JPanel{ 
    private int lignes;
    private int col;
    private Object[][] grille;
    private Image fond_ecran; 
    


    public Carte(int lignes, int col) {
    this.lignes = lignes;
    this.col = col;
    this.grille = new Object[lignes][col];
    this.fond_ecran = new ImageIcon("Images/carte.jpg").getImage();
    regenererResources(10, 5);
    }


    public int getLignes(){
        return lignes;
    }

    public int getCol(){
        return col;
    }

    public Object[][] getGrille() {
        return grille;
    }

    public void ajouterObjet(int x, int y, Object objet){
        if (x >= 0 && x < this.lignes && y >= 0 && y < this.col){
            grille[x][y] = objet;
        }
    }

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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fond_ecran != null) {
            g.drawImage(fond_ecran, 0, 0, getWidth(), getHeight(), this);
        }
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
        }
}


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