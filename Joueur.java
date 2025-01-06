import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class Joueur {
    private Inventaire inventaire;
    private Image image;
    private int x;
    private int y;
    private int or = 0;

    public Joueur(int lignes, int cols){
        this.inventaire = new Inventaire();
        this.image = new ImageIcon("Images/perso.png").getImage();
        Random random = new Random();
        this.x = random.nextInt(lignes);
        this.y = random.nextInt(cols);
    
    }
    public Inventaire getInventaire(){
        return inventaire;
    }

    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }

    public void setPosition(int nx, int ny){
        this.x = nx;
        this.y = ny;
    }

    public Image getImage(){
        return this.image;
    }

    public void marcher(int directionX, int directionY, int lignes, int col, Object[][] grille) {
        int nouveauX = x + directionX;
        int nouveauY = y + directionY;
        if (nouveauX >= 0 && nouveauX < lignes && nouveauY >= 0 && nouveauY < col) {
            if (grille[nouveauX][nouveauY] == null) {
                x = nouveauX;
                y = nouveauY;
            }
        }
    }

    public int getOr() {
        return or;
    }

    public void ajouterOr(int montant) {
        if (montant > 0) {
            this.or += montant;
        }
    }

    public void retirerOr(int montant) {
        if (montant > 0 && this.or >= montant) {
            this.or -= montant;
        }
    }
    
    
}