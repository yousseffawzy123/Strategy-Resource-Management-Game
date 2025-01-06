public class SystemdArtisanat {
    public boolean artisanat(Object resource, Inventaire inventaire) {
        if (resource == ResourceTypes.RessourcesIntermediaires.ACIER) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.MINERAI_DE_FER, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.CHARBON, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.MINERAI_DE_FER, 2);
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.CHARBON, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.ACIER, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesIntermediaires.FILS) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.MINERAI_DE_CUIVRE, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.MINERAI_DE_CUIVRE, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.FILS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesIntermediaires.CIRCUITS) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.FILS, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.OR, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.FILS, 2);
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.OR, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesIntermediaires.PLAQUES) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.ACIER, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.ACIER, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesIntermediaires.PLAQUES, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.MOTEUR) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 1)) {

                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.MOTEUR, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.BATTERIE) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.OR, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.FILS, 2) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesDeBases.CHARBON, 1)) {
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.OR, 2);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.FILS, 2);
                inventaire.supprimer(ResourceTypes.RessourcesDeBases.CHARBON, 1);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.BATTERIE, 1);
                return true;
            }
        } else if (resource == ResourceTypes.RessourcesAvancees.NOYAU_MACHINE) {
            if (inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 3) &&
                inventaire.aunarticlee(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2)) {
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.CIRCUITS, 3);
                inventaire.supprimer(ResourceTypes.RessourcesIntermediaires.PLAQUES, 2);
                inventaire.ajouterarticle(ResourceTypes.RessourcesAvancees.NOYAU_MACHINE, 1);
                return true;
            }
        }
        return false;
    }
}
