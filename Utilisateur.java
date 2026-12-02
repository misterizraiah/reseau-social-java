
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Utilisateur {

    private int id;
    private String nom;
    private LocalDateTime dateInscription;
    private ListeAmis amis;
    private ListePublications publications;

    // Constructeur
    public Utilisateur(int id, String nom) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom invalide.");
        }

        this.id = id;
        this.nom = nom;
        this.dateInscription = LocalDateTime.now();

        this.publications = new ListePublications();
        this.amis = new ListeAmis();
    }

    // Modifier le nom
    public boolean modifierNom(String nouveauNom) {

        if (nouveauNom == null || nouveauNom.trim().isEmpty()) {
            return false;
        }

        this.nom = nouveauNom.trim();

        return true;
    }

    // Publier un contenu
    public void publier(int idPublication, String contenu) {

        Publication nouvelle = new Publication(idPublication, contenu);

        publications.ajouter(nouvelle);
    }

    // Ajouter une publication existante
    public void ajouterPublication(Publication publication) {
        publications.ajouter(publication);
    }

    // Afficher les publications
    public void afficherPublications() {
        publications.afficher();
    }

    // Nombre de publications
    public int nombrePublications() {
        return publications.taille();
    }

    // Rechercher une publication
    public Publication rechercherPublication(int id) {
        return publications.rechercher(id);
    }

    // Supprimer une publication
    public boolean supprimerPublication(int id) {
        return publications.supprimer(id);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public LocalDateTime getDateInscription() {
        return dateInscription;
    }

    public ListePublications getPublications() {
        return publications;
    }

    // Affichage de l'utilisateur
    @Override
    public String toString() {

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return "ID : " + id
                + "\nNom : " + nom
                + "\nDate d'inscription : "
                + dateInscription.format(format)
                + "\nNombre de publications : "
                + nombrePublications();
    }

    // Ajouter un ami
    public boolean ajouterAmi(Utilisateur utilisateur) {
        return amis.ajouter(utilisateur);
    }

    // Supprimer un ami
    public boolean supprimerAmi(int id) {
        return amis.supprimer(id);
    }

    // Afficher les amis
    public void afficherAmis() {
        amis.afficher();
    }

    // Nombre d'amis
    public int nombreAmis() {
        return amis.taille();
    }

    // Obtenir la liste des amis
    public ListeAmis getAmis() {
        return amis;
    }

    // Modifier une publication
    public boolean modifierPublication(int id, String contenu) {
        return publications.modifier(id, contenu);
    }

    // Nombre total de commentaires de ses publications
    public int nombreTotalCommentaires() {
        return publications.nombreTotalCommentaires();
    }
}
