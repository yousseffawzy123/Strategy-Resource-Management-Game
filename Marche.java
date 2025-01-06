import java.util.HashMap;
import java.util.Map;

public class Marche {
    private Joueur joueur;
    private Map<Object, Integer> prixArticles;
    private Map<String, Integer> prixMachines;

    public Marche(Joueur joueur) {
        this.joueur = joueur;
        this.prixArticles = new HashMap<>();
        this.prixMachines = new HashMap<>();
        prixArticles.put(ResourceTypes.RessourcesAvancees.MOTEUR, 30);
        prixArticles.put(ResourceTypes.RessourcesAvancees.BATTERIE, 50);
        prixArticles.put(ResourceTypes.RessourcesAvancees.NOYAU_MACHINE, 100);
        prixMachines.put("Collecteur", 250);
        prixMachines.put("Fabricateur", 500);
    }

    public Map<Object, Integer> getPrixArticles() {
        return prixArticles;
    }


    public void vendreArticle(Object article, int quantite) {
        if (joueur.getInventaire().contientArticle(article, quantite)) {
            int prix = prixArticles.getOrDefault(article, 0) * quantite;
            joueur.getInventaire().supprimer(article, quantite);
            joueur.getInventaire().ajouterarticle(ResourceTypes.RessourcesDeBases.OR, prix);
            System.out.println("Vendu " + quantite + " x " + article + " pour " + prix + " pièces d'or.");
        } else {
            System.out.println("Vous n'avez pas assez");
        }
    }
    
    

    
}
