
class Graphe {

    // Noeud représentant un utilisateur
    class NoeudGraphe {

        Utilisateur utilisateur;
        Arc premierArc;
        NoeudGraphe suivant;

        NoeudGraphe(Utilisateur utilisateur) {
            this.utilisateur = utilisateur;
            this.premierArc = null;
            this.suivant = null;
        }
    }

    // Arc représentant un abonnement
    class Arc {

        NoeudGraphe destination;
        Arc suivant;

        Arc(NoeudGraphe destination) {
            this.destination = destination;
            this.suivant = null;
        }
    }

    // Premier noeud du graphe
    private NoeudGraphe debut;

    // Ajouter un utilisateur dans le graphe
    public boolean ajouterUtilisateur(Utilisateur utilisateur) {

        if (utilisateur == null ||
                rechercherUtilisateur(utilisateur.getId()) != null) {
            return false;
        }

        NoeudGraphe nouveau = new NoeudGraphe(utilisateur);

        if (debut == null) {
            debut = nouveau;
        } else {

            NoeudGraphe courant = debut;

            while (courant.suivant != null) {
                courant = courant.suivant;
            }

            courant.suivant = nouveau;
        }

        return true;
    }

    // Rechercher un utilisateur par son ID
    public NoeudGraphe rechercherUtilisateur(int id) {

        NoeudGraphe courant = debut;

        while (courant != null) {

            if (courant.utilisateur.getId() == id) {
                return courant;
            }

            courant = courant.suivant;
        }

        return null;
    }

    // Ajouter un abonnement
    // idAbonne : celui qui suit
    // idCible : celui qui est suivi
    public boolean abonner(int idAbonne, int idCible) {

        NoeudGraphe source = rechercherUtilisateur(idAbonne);
        NoeudGraphe destination = rechercherUtilisateur(idCible);

        // Vérifier les utilisateurs
        if (source == null || destination == null) {
            return false;
        }

        // Interdire de se suivre soi-même
        if (idAbonne == idCible) {
            return false;
        }

        // Vérifier si l'abonnement existe déjà
        if (contientArc(source, idCible)) {
            return false;
        }

        Arc nouveau = new Arc(destination);

        // Ajouter l'arc à la fin
        if (source.premierArc == null) {
            source.premierArc = nouveau;
        } else {

            Arc courant = source.premierArc;

            while (courant.suivant != null) {
                courant = courant.suivant;
            }

            courant.suivant = nouveau;
        }

        return true;
    }

    // Vérifier si un abonnement existe
    private boolean contientArc(NoeudGraphe source, int idCible) {

        Arc courant = source.premierArc;

        while (courant != null) {

            if (courant.destination.utilisateur.getId() == idCible) {
                return true;
            }

            courant = courant.suivant;
        }

        return false;
    }

    // Supprimer un abonnement
    public boolean desabonner(int idAbonne, int idCible) {

        NoeudGraphe source = rechercherUtilisateur(idAbonne);

        if (source == null) {
            return false;
        }

        Arc courant = source.premierArc;
        Arc precedent = null;

        while (courant != null) {

            if (courant.destination.utilisateur.getId() == idCible) {

                if (precedent == null) {
                    source.premierArc = courant.suivant;
                } else {
                    precedent.suivant = courant.suivant;
                }

                return true;
            }

            precedent = courant;
            courant = courant.suivant;
        }

        return false;
    }

    // Afficher les abonnements d'un utilisateur
    public void afficherAbonnements(int id) {

        NoeudGraphe source = rechercherUtilisateur(id);

        if (source == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }

        Arc courant = source.premierArc;

        System.out.println("Abonnements de "
                + source.utilisateur.getNom() + " :");

        if (courant == null) {
            System.out.println("Aucun abonnement.");
            return;
        }

        while (courant != null) {

            System.out.println(
                    courant.destination.utilisateur.getNom());

            courant = courant.suivant;
        }
    }

    // Afficher les abonnes d'un utilisateur
    public void afficherAbonnes(int id) {

        NoeudGraphe cible = rechercherUtilisateur(id);

        if (cible == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }

        NoeudGraphe courant = debut;
        int compteur = 0;

        System.out.println("Abonnes de "
                + cible.utilisateur.getNom() + " :");

        while (courant != null) {

            if (contientArc(courant, id)) {

                System.out.println(courant.utilisateur.getNom());
                compteur++;
            }

            courant = courant.suivant;
        }

        if (compteur == 0) {
            System.out.println("Aucun abonne.");
        }
    }

    // Compter les abonnements
    public int nombreAbonnements(int id) {

        NoeudGraphe source = rechercherUtilisateur(id);

        if (source == null) {
            return -1;
        }

        int compteur = 0;
        Arc courant = source.premierArc;

        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }

        return compteur;
    }

    // Compter les abonnes
    public int nombreAbonnes(int id) {

        if (rechercherUtilisateur(id) == null) {
            return -1;
        }

        int compteur = 0;
        NoeudGraphe courant = debut;

        while (courant != null) {

            if (contientArc(courant, id)) {
                compteur++;
            }

            courant = courant.suivant;
        }

        return compteur;
    }

    // Afficher tous les utilisateurs du graphe
    public void afficherUtilisateurs() {

        NoeudGraphe courant = debut;

        while (courant != null) {

            System.out.println(
                    courant.utilisateur.getNom());

            courant = courant.suivant;
        }
    }

    // Supprimer un utilisateur et ses relations
    public boolean supprimerUtilisateur(int id) {

        NoeudGraphe courant = debut;
        NoeudGraphe precedent = null;

        while (courant != null &&
                courant.utilisateur.getId() != id) {

            precedent = courant;
            courant = courant.suivant;
        }

        if (courant == null) {
            return false;
        }

        // Supprimer les arcs qui pointent vers cet utilisateur
        NoeudGraphe source = debut;

        while (source != null) {

            Arc arc = source.premierArc;
            Arc precArc = null;

            while (arc != null) {

                if (arc.destination == courant) {

                    if (precArc == null) {
                        source.premierArc = arc.suivant;
                    } else {
                        precArc.suivant = arc.suivant;
                    }

                    break;
                }

                precArc = arc;
                arc = arc.suivant;
            }

            source = source.suivant;
        }

        // Supprimer le noeud du graphe
        if (precedent == null) {
            debut = courant.suivant;
        } else {
            precedent.suivant = courant.suivant;
        }

        return true;
    }

    // Compter les utilisateurs dans le graphe
    private int nombreUtilisateursGraphe() {

        int compteur = 0;
        NoeudGraphe courant = debut;

        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }

        return compteur;
    }

    // Transformer les utilisateurs du graphe en tableau
    private NoeudGraphe[] creerTableauNoeuds() {

        int taille = nombreUtilisateursGraphe();

        NoeudGraphe[] tableau = new NoeudGraphe[taille];

        NoeudGraphe courant = debut;
        int i = 0;

        while (courant != null) {

            tableau[i] = courant;

            i++;
            courant = courant.suivant;
        }

        return tableau;
    }

    // Rechercher la position d'un utilisateur dans le tableau
    private int indiceNoeud(NoeudGraphe[] tableau, int id) {

        for (int i = 0; i < tableau.length; i++) {

            if (tableau[i].utilisateur.getId() == id) {
                return i;
            }
        }

        return -1;
    }

    // Construire le chemin trouvé
    private String construireChemin(
            int[] precedent,
            int depart,
            int arrivee,
            NoeudGraphe[] tableau) {

        int[] chemin = new int[tableau.length];
        int taille = 0;

        int courant = arrivee;

        while (courant != -1) {

            chemin[taille] = courant;
            taille++;

            if (courant == depart) {
                break;
            }

            courant = precedent[courant];
        }

        if (taille == 0 || chemin[taille - 1] != depart) {
            return "Aucun chemin trouve.";
        }

        String resultat = "Chemin : ";

        for (int i = taille - 1; i >= 0; i--) {

            resultat += tableau[chemin[i]].utilisateur.getNom();

            if (i > 0) {
                resultat += " -> ";
            }
        }

        return resultat;
    }

    // DFS : recherche en profondeur
    public String DFS(int idDepart, int idArrivee) {

        NoeudGraphe[] tableau = creerTableauNoeuds();

        int depart = indiceNoeud(tableau, idDepart);
        int arrivee = indiceNoeud(tableau, idArrivee);

        if (depart == -1 || arrivee == -1) {
            return "Utilisateur introuvable.";
        }

        int taille = tableau.length;

        boolean[] visite = new boolean[taille];
        int[] precedent = new int[taille];
        int[] pile = new int[taille];

        for (int i = 0; i < taille; i++) {
            precedent[i] = -1;
        }

        int sommet = -1;

        // Empiler le point de depart
        sommet++;
        pile[sommet] = depart;

        visite[depart] = true;

        while (sommet >= 0) {

            // Retirer un utilisateur de la pile
            int courant = pile[sommet];
            sommet--;

            if (courant == arrivee) {
                break;
            }

            // Parcourir ses abonnements
            Arc arc = tableau[courant].premierArc;

            while (arc != null) {

                int voisin = indiceNoeud(
                        tableau,
                        arc.destination.utilisateur.getId());

                if (!visite[voisin]) {

                    visite[voisin] = true;
                    precedent[voisin] = courant;

                    sommet++;
                    pile[sommet] = voisin;
                }

                arc = arc.suivant;
            }
        }

        if (!visite[arrivee]) {
            return "Aucun chemin trouve.";
        }

        return construireChemin(
                precedent, depart, arrivee, tableau);
    }

    // BFS : recherche en largeur
    public String BFS(int idDepart, int idArrivee) {

        NoeudGraphe[] tableau = creerTableauNoeuds();

        int depart = indiceNoeud(tableau, idDepart);
        int arrivee = indiceNoeud(tableau, idArrivee);

        if (depart == -1 || arrivee == -1) {
            return "Utilisateur introuvable.";
        }

        int taille = tableau.length;

        boolean[] visite = new boolean[taille];
        int[] precedent = new int[taille];
        int[] file = new int[taille];

        for (int i = 0; i < taille; i++) {
            precedent[i] = -1;
        }

        int debutFile = 0;
        int finFile = 0;

        // Ajouter le depart dans la file
        file[finFile] = depart;
        finFile++;

        visite[depart] = true;

        while (debutFile < finFile) {

            // Retirer le premier element
            int courant = file[debutFile];
            debutFile++;

            if (courant == arrivee) {
                break;
            }

            // Parcourir les abonnements
            Arc arc = tableau[courant].premierArc;

            while (arc != null) {

                int voisin = indiceNoeud(
                        tableau,
                        arc.destination.utilisateur.getId());

                if (!visite[voisin]) {

                    visite[voisin] = true;
                    precedent[voisin] = courant;

                    file[finFile] = voisin;
                    finFile++;
                }

                arc = arc.suivant;
            }
        }

        if (!visite[arrivee]) {
            return "Aucun chemin trouve.";
        }

        return construireChemin(
                precedent, depart, arrivee, tableau);
    }

    // Modifier le nom d'un utilisateur
    public boolean modifierUtilisateur(int id, String nouveauNom) {

        NoeudGraphe utilisateur = rechercherUtilisateur(id);

        if (utilisateur == null) {
            return false;
        }

        return utilisateur.utilisateur.modifierNom(nouveauNom);
    }

    // Vérifier si un utilisateur suit un autre
    public boolean estAbonne(int idAbonne, int idCible) {

        NoeudGraphe source = rechercherUtilisateur(idAbonne);

        if (source == null || rechercherUtilisateur(idCible) == null) {
            return false;
        }

        return contientArc(source, idCible);
    }

    // Afficher tous les utilisateurs avec leurs informations
    public void afficherTousLesUtilisateurs() {

        NoeudGraphe courant = debut;

        if (courant == null) {
            System.out.println("Aucun utilisateur.");
            return;
        }

        while (courant != null) {

            System.out.println("--------------------");
            System.out.println(courant.utilisateur);

            courant = courant.suivant;
        }
    }

    // Compter le nombre total d'utilisateurs
    public int nombreUtilisateurs() {
        return nombreUtilisateursGraphe();
    }

    // Obtenir un utilisateur selon sa position dans le graphe
    // La première position est 0
    public Utilisateur getUtilisateurParPosition(int position) {

        if (position < 0) {
            return null;
        }

        NoeudGraphe courant = debut;
        int compteur = 0;

        while (courant != null) {

            if (compteur == position) {
                return courant.utilisateur;
            }

            compteur++;
            courant = courant.suivant;
        }

        return null;
    }

    // Compter tous les abonnements du réseau
    public int nombreTotalAbonnements() {

        int total = 0;
        NoeudGraphe courant = debut;

        while (courant != null) {

            total += nombreAbonnements(
                    courant.utilisateur.getId());

            courant = courant.suivant;
        }

        return total;
    }
}