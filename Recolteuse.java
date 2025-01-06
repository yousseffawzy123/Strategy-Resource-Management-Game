<<<<<<< HEAD
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.Timer;
=======
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;
import java.util.HashMap;
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64

public class Recolteuse {
    private int x;
    private int y;
<<<<<<< HEAD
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
=======
    private Inventaire inventaire;
    private ImageIcon image;
     private Map<Point, Object> carteDesRessources;

    // Constructeur de la récolteuse avec initialisation
    public Recolteuse(int x, int y) {
        this.x = x;
        this.y = y;
        this.inventaire = new Inventaire();
        this.image = new ImageIcon("Images/recolteuse.png");
        this.carteDesRessources = new HashMap<>();

        // Exemple d'ajout de ressources à l'inventaire (juste à des fins de test)
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.BOIS, 20);
        inventaire.ajouterarticle(ResourceTypes.RessourcesDeBases.PIERRE, 10);
        startRecolteAutomatique(carteDesRessources);
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

<<<<<<< HEAD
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
=======
    public Image getImage() {
        return image.getImage();
    }

    public Inventaire getInventaire() {
        return inventaire;
    }

   public void recolterAutomatiquement(Map<Point, Object> carteDesRessources) {
    // Vérifier la ressource à la position actuelle de la récolteuse
    Point pointActuel = new Point(this.x, this.y);
    if (carteDesRessources.containsKey(pointActuel)) {
        Object ressource = carteDesRessources.get(pointActuel);

        // Ajouter la ressource à l'inventaire de la récolteuse
        inventaire.ajouterarticle(ressource, 1);

        // Retirer la ressource de la carte
        carteDesRessources.remove(pointActuel);

        System.out.println("Ressource récoltée à " + pointActuel + ": " + ressource);
    }

    // Vérifier les ressources autour de la récolteuse dans une zone 3x3 (autour d'elle)
    for (int dx = -1; dx <= 1; dx++) {
        for (int dy = -1; dy <= 1; dy++) {
            int voisinX = this.x + dx;
            int voisinY = this.y + dy;

            Point pointVoisin = new Point(voisinX, voisinY);
            if (carteDesRessources.containsKey(pointVoisin)) {
                Object ressource = carteDesRessources.get(pointVoisin);

                // Ajouter la ressource à l'inventaire de la récolteuse
                inventaire.ajouterarticle(ressource, 1);

                // Retirer la ressource de la carte
                carteDesRessources.remove(pointVoisin);

                System.out.println("Ressource récoltée à " + pointVoisin + ": " + ressource);
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64
            }
        }
    }
}
<<<<<<< HEAD
=======


     public void startRecolteAutomatique(Map<Point, Object> carteDesRessources) {
        Timer timer = new Timer(1000, e -> recolterAutomatiquement(carteDesRessources));
        timer.start();
    }

    public void afficherInventaire(Recolteuse recolteuse, Joueur joueur) {
    // Création de la fenêtre pour l'inventaire
    JFrame fenetre = new JFrame("Inventaire de la Récolteuse");
    fenetre.setSize(600, 400);
    fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    fenetre.setLayout(new BorderLayout());

    // Panneau pour afficher les ressources dans l'inventaire
    JPanel inventoryPanel = new JPanel();
    inventoryPanel.setLayout(new BoxLayout(inventoryPanel, BoxLayout.Y_AXIS));
    inventoryPanel.setBackground(Color.WHITE); // Couleur de fond blanche

    // Ajouter un JScrollPane pour permettre le défilement
    JScrollPane scrollPane = new JScrollPane(inventoryPanel);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    fenetre.add(scrollPane, BorderLayout.CENTER);

    // Vérification si l'inventaire est vide ou non
    if (inventaire.obtenirArticle().isEmpty()) {
        JLabel emptyLabel = new JLabel("L'inventaire est vide.");
        emptyLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        inventoryPanel.add(emptyLabel);
    } else {
        // Récupérer la map des images des ressources
        Map<Object, ImageIcon> resourceImageMap = ResourceTypes.createResourceImageMap();

        // Afficher chaque ressource de l'inventaire avec son image
        for (Map.Entry<Object, Integer> entry : inventaire.obtenirArticle().entrySet()) {
            Object resource = entry.getKey();
            int quantity = entry.getValue();

            // Créer un JPanel pour chaque ressource
            JPanel resourcePanel = new JPanel();
            resourcePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            resourcePanel.setBackground(Color.WHITE);

            // Récupérer l'image associée à la ressource
            ImageIcon icon = resourceImageMap.get(resource);

            // Redimensionner l'image pour qu'elle ait une taille cohérente
            Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));

            // Ajouter le nom et la quantité de la ressource
            JLabel textLabel = new JLabel(resource.toString() + " : " + quantity);
            textLabel.setFont(new Font("Arial", Font.PLAIN, 16));

            // Ajouter l'image et le texte au JPanel
            resourcePanel.add(imageLabel);
            resourcePanel.add(textLabel);

            // Ajouter le JPanel au panneau principal
            inventoryPanel.add(resourcePanel);
        }
    }
     // Créer un bouton "Récolter"
    JButton recolterButton = new JButton("Récolter");
    recolterButton.setFont(new Font("Arial", Font.BOLD, 16));
    recolterButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Transférer les ressources de la Récolteuse au Joueur
            transfererRessources( recolteuse ,joueur);
            // Fermer la fenêtre de l'inventaire
            fenetre.dispose();
        }
    });
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(recolterButton);
    fenetre.add(buttonPanel, BorderLayout.SOUTH);

    fenetre.setVisible(true);
}
private void transfererRessources( Recolteuse recolteuse,Joueur joueur) {
    // Obtenir l'inventaire de la récolteuse et du joueur
    Map<Object, Integer> resourcesFromRecolteuse = recolteuse.getInventaire().obtenirArticle();
    Inventaire joueurInventaire = joueur.getInventaire();

    // Transférer chaque ressource
    for (Map.Entry<Object, Integer> entry : resourcesFromRecolteuse.entrySet()) {
        Object resource = entry.getKey();
        int quantity = entry.getValue();
        // Ajouter la ressource au joueur
        joueurInventaire.ajouterarticle(resource, quantity);
    }

    // Vider l'inventaire de la récolteuse après le transfert
    recolteuse.getInventaire().viderInventaire();

    // Afficher un message de confirmation
    JOptionPane.showMessageDialog(null, "Ressources récoltées et transférées au joueur.");
}


    // Méthode pour simuler l'ajout de ressources à l'inventaire de la récolteuse
    public void ajouterRessource(Object ressource, int quantite) {
        inventaire.ajouterarticle(ressource, quantite);
    }
}
>>>>>>> 12794725d6faae9b444f397e19a8b58e1267ea64
