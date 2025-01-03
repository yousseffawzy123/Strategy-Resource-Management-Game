import java.awt.*;
import javax.swing.*;

public class Carte extends JPanel{ 
    private int lignes;
    private int col;
    private Object[][] grille;
    private Image fond_ecran; 
    


    public Carte(int lignes, int col){
        this.lignes = lignes;
        this.col = col;
        this.grille = new Object[lignes][col];
        this.fond_ecran = new ImageIcon("Images/carte.jpg").getImage();
        
    }

    public int getLignes(){
        return lignes;
    }

    public int getCol(){
        return col;
    }

    public void ajouterObjet(int x, int y, Object objet){
        if (x >= 0 && x < this.lignes && y >= 0 && y < this.col){
            grille[x][y] = objet;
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
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 1; i < lignes; i++) {
            g.drawLine(0, i * longueur_cell, getWidth(), i * longueur_cell);
        }
        for (int j = 1; j < col; j++) {
            g.drawLine(j * largeur_cell, 0, j * largeur_cell, getHeight());
        }

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < col; j++) {
                Object cellContent = grille[i][j];
                if (cellContent instanceof Joueur joueur) {
                    g.drawImage(joueur.getImage(), j * largeur_cell, i * longueur_cell, largeur_cell, longueur_cell, this);
                }
            }
        }
    }

    public void ChangerPositionJoueur(int ancienX, int ancienY, int nouveauX, int nouveauY, Joueur joueur){
        grille[ancienX][ancienY] = null;
        grille[nouveauX][nouveauY] = joueur;
    }


}