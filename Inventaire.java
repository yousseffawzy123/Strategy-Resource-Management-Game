import java.util.HashMap;
import java.util.Map;

public class Inventaire {
    private final HashMap<Object, Integer> items;

    public Inventaire() {
        this.items = new HashMap<>();
    }

    public void ajouterarticle(Object article, int quantite) {
        if (quantite > 0) {
            items.put(article, items.getOrDefault(article, 0) + quantite);
            System.out.println("Ajouté " + quantite + " x " + article + " dans l'inventaire.");
        }
    }

    public void supprimer(Object article, int quantite) {
        if (items.containsKey(article)) {
            int currentQuantity = items.get(article);
            if (currentQuantity > quantite) {
                items.put(article, currentQuantity - quantite);
            } else {
                items.remove(article);
            }
            System.out.println("Supprimé " + quantite + " x " + article + " de l'inventaire.");
        }
    }

    public int getnombredarticle(Object resource) {
        return items.getOrDefault(resource, 0);
    }

    public boolean aunarticlee(Object resource, int quantity) {
        return getnombredarticle(resource) >= quantity;
    }

    public void printInventory() {
        System.out.println("contenu de l'inventaire:");
        for (Map.Entry<Object, Integer> entry : items.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue());
        }
    }
    public void viderInventaire() {
    this.items.clear(); // 'articles' est la map qui contient les ressources
}

    public HashMap<Object, Integer> obtenirArticle(){
        return items;
    }

    public boolean contientArticle(Object article, int quantite) {
        return items.getOrDefault(article, 0) >= quantite;
    }
    
}