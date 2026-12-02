
class FileCommentaires {

    class Noeud {
        Commentaire commentaire;
        Noeud suivant;

        Noeud(Commentaire commentaire) {
            this.commentaire = commentaire;
            this.suivant = null;
        }
    }

    private Noeud debut;
    private Noeud fin;

    // Ajouter un commentaire
    public void enfiler(Commentaire commentaire) {

        if (commentaire == null) {
            return;
        }

        Noeud nouveau = new Noeud(commentaire);

        if (debut == null) {
            debut = nouveau;
            fin = nouveau;
        } else {
            fin.suivant = nouveau;
            fin = nouveau;
        }
    }

    // Retirer le premier commentaire
    public Commentaire defiler() {

        if (debut == null) {
            return null;
        }

        Commentaire resultat = debut.commentaire;

        debut = debut.suivant;

        if (debut == null) {
            fin = null;
        }

        return resultat;
    }

    // Afficher les commentaires dans la console
    public void afficher() {

        Noeud courant = debut;

        if (courant == null) {
            System.out.println("Aucun commentaire.");
            return;
        }

        while (courant != null) {
            System.out.println(courant.commentaire);
            courant = courant.suivant;
        }
    }

    // Compter les commentaires
    public int taille() {

        int compteur = 0;
        Noeud courant = debut;

        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }

        return compteur;
    }

    // Consulter un commentaire sans le supprimer
    public Commentaire getCommentaire(int position) {

        if (position < 0) {
            return null;
        }

        Noeud courant = debut;
        int compteur = 0;

        while (courant != null) {

            if (compteur == position) {
                return courant.commentaire;
            }

            compteur++;
            courant = courant.suivant;
        }

        return null;
    }
}
