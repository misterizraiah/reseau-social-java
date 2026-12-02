
class ListePublications {

    // Classe représentant un noeud
    class Noeud {

        Publication publication;
        Noeud suivant;

        Noeud(Publication publication) {
            this.publication = publication;
            this.suivant = null;
        }
    }

    private Noeud tete;

    // Ajouter une publication
    public boolean ajouter(Publication publication) {

        if (publication == null) {
            return false;
        }

        // Vérifier les doublons
        if (rechercher(publication.getId()) != null) {
            return false;
        }

        Noeud nouveau = new Noeud(publication);

        if (tete == null) {
            tete = nouveau;
        } else {

            Noeud courant = tete;

            while (courant.suivant != null) {
                courant = courant.suivant;
            }

            courant.suivant = nouveau;
        }

        return true;
    }

    // Afficher les publications
    public void afficher() {

        Noeud courant = tete;

        if (courant == null) {
            System.out.println("Aucune publication.");
            return;
        }

        while (courant != null) {

            System.out.println(courant.publication);
            System.out.println("----------------------");

            courant = courant.suivant;
        }
    }

    // Rechercher une publication
    public Publication rechercher(int id) {

        Noeud courant = tete;

        while (courant != null) {

            if (courant.publication.getId() == id) {
                return courant.publication;
            }

            courant = courant.suivant;
        }

        return null;
    }

    // Modifier une publication
    public boolean modifier(int id, String nouveauContenu) {

        Publication publication = rechercher(id);

        if (publication == null) {
            return false;
        }

        return publication.modifierContenu(nouveauContenu);
    }

    // Supprimer une publication
    public boolean supprimer(int id) {

        if (tete == null) {
            return false;
        }

        if (tete.publication.getId() == id) {
            tete = tete.suivant;
            return true;
        }

        Noeud courant = tete;

        while (courant.suivant != null) {

            if (courant.suivant.publication.getId() == id) {

                courant.suivant = courant.suivant.suivant;
                return true;
            }

            courant = courant.suivant;
        }

        return false;
    }

    // Compter les publications
    public int taille() {

        int compteur = 0;
        Noeud courant = tete;

        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }

        return compteur;
    }

    // Obtenir une publication selon sa position
    public Publication getPublication(int position) {

        if (position < 0) {
            return null;
        }

        Noeud courant = tete;
        int compteur = 0;

        while (courant != null) {

            if (compteur == position) {
                return courant.publication;
            }

            compteur++;
            courant = courant.suivant;
        }

        return null;
    }

    // Compter tous les commentaires
    public int nombreTotalCommentaires() {

        int compteur = 0;
        Noeud courant = tete;

        while (courant != null) {

            compteur += courant.publication.nombreCommentaires();

            courant = courant.suivant;
        }

        return compteur;
    }
}
