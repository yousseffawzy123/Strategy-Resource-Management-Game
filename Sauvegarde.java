import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class Sauvegarde {
    private Carte carte;
    private Joueur joueur;

    public Sauvegarde(Carte carte, Joueur joueur){
        this.carte = carte;
        this.joueur = joueur;
    }

    public void sauvegarder_la_partie(String fichier){
        try (FileWriter writer = new FileWriter(fichier)) {
            writer.write("Inventaire:\n");
            for (Map.Entry<Object, Integer> entry : joueur.getInventaire().obtenirArticle().entrySet()) {
                writer.write(entry.getKey().toString() + ": " + entry.getValue() + "\n");
            }
            System.out.println("Votre partie a etait sauvegarder dans le fichier: " + fichier);
        } catch (IOException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }

    public void loadGame(String fichier) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {
            String line;
            line = reader.readLine();
            if (line == null || !line.equals("Inventaire:")) {
                System.err.println("Erreur: Fichier de sauvegarde invalide ou corrompu.");
                return;
            }
            while ((line = reader.readLine()) != null && !line.isEmpty()) {
                System.out.println("Processing line: " + line);
                String[] parts = line.split(":\\s*");
                if (parts.length == 2) {
                    try {
                        String resourceName = parts[0].trim();
                        int quantity = Integer.parseInt(parts[1].trim());
                        ResourceTypes.RessourcesDeBases resource = ResourceTypes.RessourcesDeBases.valueOf(resourceName);
                        joueur.getInventaire().ajouterarticle(resource, quantity);
                        System.out.println("Ajouté à l'inventaire: " + resource + " (" + quantity + ")");
                    } catch (NumberFormatException e) {
                        System.err.println("Erreur: Valeur invalide pour la ligne - " + line);
                    } catch (IllegalArgumentException e) {
                        System.err.println("Erreur: Ressource inconnue - " + line);
                    }
            }
            carte.genererRessourcesAleatoires(8);
        }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
    

    
}
