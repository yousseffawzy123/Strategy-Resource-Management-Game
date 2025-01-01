public class SystemdArtisanat {

    // Méthode pour effectuer l'artisanat
    public boolean artisanat(Object resource, Inventaire inventaire) {
        if (resource == ResourceTypes.RessourcesIntermediaires.ACIER) {
            // Recette: Minerai de fer + Charbon
            if (inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.MINERAI_DE_FER, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.CHARBON, 1)) {

                inventaire.supprimer(ResourceTypes.RessourcesDeBases.MINERAI_DE_FER, 2);
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.CHARBON, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.ACIER, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesIntermediaires.FILS) {
            // Recette: Minerai de cuivre (Cuivre)
            if (inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.MINERAI_DE_CUIVRE, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.MINERAI_DE_CUIVRE, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.FILS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesIntermediaires.CIRCUITS) {
            // Recette: Fils (Fils) + Or (Or)
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.FILS, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.OR, 1)) {

                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.FILS, 2);
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.OR, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesIntermediaires.PLAQUES) {
            // Recette: Acier (Acier)
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.ACIER, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.ACIER, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.PLAQUES, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.ACTUATEURS) {
            // Recette: 2 Plaques d'acier + 1 Circuit
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 1)) {

                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.ACTUATEURS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.CELLULES_ENERGETIQUES) {
            // Recette: 2 Or + 2 Fils + 1 Charbon
            if (inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.OR, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.FILS, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.CHARBON, 1)) {

                inventaire.supprimer(ResourceTypes.RessourcesDeBases.OR, 2);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.FILS, 2);
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.CHARBON, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.CELLULES_ENERGETIQUES, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.NOYAU_MACHINE) {
            // Recette: 3 Circuits + 2 Plaques d'acier
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 3) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2)) {

                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 3);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.NOYAU_MACHINE, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.CADRE_ROBOT) {
            // Recette: 4 Plaques d'acier + 2 Briques
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.PLAQUES, 4) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.BRIQUES, 2)) {

                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.PLAQUES, 4);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.BRIQUES, 2);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.CADRE_ROBOT, 1);
                return true;
            }
        }

        // Si aucune recette valide n'est trouvée, l'artisanat échoue
        System.out.println("L'artisanat a échoué : pas assez de ressources ou recette invalide");
        return false;
    }
}
