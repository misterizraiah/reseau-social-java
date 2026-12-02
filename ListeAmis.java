class ListeAmis {

    // Classe représentant un noeud
    class Noeud {
        Utilisateur utilisateur;
        Noeud precedent;
        Noeud suivant;

        Noeud(Utilisateur utilisateur) {
            this.utilisateur = utilisateur;
            this.precedent = null;
            this.suivant = null;
        }
    }

    private Noeud tete;
    private Noeud fin;

    // Ajouter un ami
    public boolean ajouter(Utilisateur utilisateur) {

        if (utilisateur == null || contient(utilisateur.getId())) {
            return false;
        }

        Noeud nouveau = new Noeud(utilisateur);

        // Si la liste est vide
        if (tete == null) {
            tete = nouveau;
            fin = nouveau;
        } else {

            nouveau.precedent = fin;
            fin.suivant = nouveau;
            fin = nouveau;
        }

        return true;
    }

    // Vérifier si un utilisateur existe déjà
    public boolean contient(int id) {

        Noeud courant = tete;

        while (courant != null) {

            if (courant.utilisateur.getId() == id) {
                return true;
            }

            courant = courant.suivant;
        }

        return false;
    }

    // Supprimer un ami
    public boolean supprimer(int id) {

        Noeud courant = tete;

        while (courant != null) {

            if (courant.utilisateur.getId() == id) {

                // Si c'est le premier noeud
                if (courant == tete) {
                    tete = courant.suivant;
                } else {
                    courant.precedent.suivant = courant.suivant;
                }

                // Si c'est le dernier noeud
                if (courant == fin) {
                    fin = courant.precedent;
                } else {
                    courant.suivant.precedent = courant.precedent;
                }

                return true;
            }

            courant = courant.suivant;
        }

        return false;
    }

    // Afficher les amis
    public void afficher() {

        Noeud courant = tete;

        if (courant == null) {
            System.out.println("Aucun ami.");
            return;
        }

        while (courant != null) {

            System.out.println(courant.utilisateur.getNom());

            courant = courant.suivant;
        }
    }

    // Compter les amis
    public int taille() {

        int compteur = 0;
        Noeud courant = tete;

        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }

        return compteur;
    }

    // Rechercher un ami
    public Utilisateur rechercher(int id) {

        Noeud courant = tete;

        while (courant != null) {

            if (courant.utilisateur.getId() == id) {
                return courant.utilisateur;
            }

            courant = courant.suivant;
        }

        return null;
    }
}