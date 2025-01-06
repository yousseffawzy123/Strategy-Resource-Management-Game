import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.Timer;

public class Recolteuse {
    private int x;
    private int y;
    private int rayon;
    private ImageIcon image;
    private Carte carte;
    private Map<Object, Integer> inventaire = new HashMap<>();
    public Map<Object, Integer> getInventaire() {
        return inventaire;
    }
    private Timer timer;

    public Recolteuse(int x, int y, Carte carte) {
        this.x = x;
        this.y = y;
        this.rayon = 2;
        this.image = new ImageIcon("Images/Recolteuse.png");
        this.carte = carte;
        timer = new Timer(3000, e -> recolter());
        timer.start();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public ImageIcon getImage() {
        return image;
    }

    public void recolter() {
        for (int i = x - rayon; i <= x + rayon; i++) {
            for (int j = y - rayon; j <= y + rayon; j++) {
                if (i >= 0 && i < carte.getLignes() && j >= 0 && j < carte.getCol()) {
                    Object cell = carte.getGrille()[i][j];
                    if (cell instanceof ResourceTypes.RessourcesDeBases ressource) {
                        inventaire.put(ressource, inventaire.getOrDefault(ressource, 0) + 1);
                        carte.getGrille()[i][j] = null;
                    }
                }
            }
        }
    }
}
