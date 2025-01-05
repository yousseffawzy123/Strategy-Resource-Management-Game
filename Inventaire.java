import java.util.HashMap;
import java.util.Map;

public class Inventaire {
    private final HashMap<Object, Integer> items;

    public Inventaire() {
        this.items = new HashMap<>();
    }

    public void ajouterarticle(Object resource, int quantity) {
        items.put(resource, items.getOrDefault(resource, 0) + quantity);
    }

    public boolean supprimer(Object resource, int quantity) {
        int currentCount = items.getOrDefault(resource, 0);
        if (currentCount >= quantity) {
            items.put(resource, currentCount - quantity);
            return true;
        }
        return false; // Not enough resources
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
    
}