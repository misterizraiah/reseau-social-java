
public class Statistiques {

    private Graphe graphe;

    // Constructeur
    public Statistiques(Graphe graphe) {
        this.graphe = graphe;
    }

    // Generer les statistiques sous forme de texte
    public String genererStatistiques() {

        int totalUtilisateurs = graphe.nombreUtilisateurs();
        int totalPublications = 0;
        int totalCommentaires = 0;

        Utilisateur plusActif = null;
        Utilisateur plusSuivi = null;

        int maxPublications = -1;
        int maxAbonnes = -1;

        if (totalUtilisateurs == 0) {
            return "Aucun utilisateur dans le reseau.";
        }

        for (int i = 0; i < totalUtilisateurs; i++) {

            Utilisateur utilisateur =
                graphe.getUtilisateurParPosition(i);

            int publications = utilisateur.nombrePublications();
            int commentaires = utilisateur.nombreTotalCommentaires();

            int abonnes = graphe.nombreAbonnes(utilisateur.getId());

            totalPublications += publications;
            totalCommentaires += commentaires;

            if (publications > maxPublications) {
                maxPublications = publications;
                plusActif = utilisateur;
            }

            if (abonnes > maxAbonnes) {
                maxAbonnes = abonnes;
                plusSuivi = utilisateur;
            }
        }

        String resultat = "";

        resultat += "====================================\n";
        resultat += "       STATISTIQUES DU RESEAU\n";
        resultat += "====================================\n\n";

        resultat += "Nombre d'utilisateurs : "
            + totalUtilisateurs + "\n";

        resultat += "Nombre de publications : "
            + totalPublications + "\n";

        resultat += "Nombre de commentaires : "
            + totalCommentaires + "\n";

        resultat += "Nombre d'abonnements : "
            + graphe.nombreTotalAbonnements() + "\n\n";

        resultat += "------------------------------------\n";
        resultat += "UTILISATEUR LE PLUS ACTIF\n";
        resultat += "------------------------------------\n";

        resultat += "Nom : " + plusActif.getNom() + "\n";
        resultat += "Publications : " + maxPublications + "\n\n";

        resultat += "------------------------------------\n";
        resultat += "UTILISATEUR LE PLUS SUIVI\n";
        resultat += "------------------------------------\n";

        resultat += "Nom : " + plusSuivi.getNom() + "\n";
        resultat += "Abonnes : " + maxAbonnes + "\n";

        resultat += "\n====================================";

        return resultat;
    }
}
