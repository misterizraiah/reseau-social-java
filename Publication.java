
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Publication {

    private int id;
    private String contenu;
    private LocalDateTime date;
    private FileCommentaires commentaires;

    // Constructeur
    public Publication(int id, String contenu) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        if (contenu == null || contenu.trim().isEmpty()) {
            throw new IllegalArgumentException("Contenu invalide.");
        }

        this.id = id;
        this.contenu = contenu.trim();
        this.date = LocalDateTime.now();

        this.commentaires = new FileCommentaires();
    }

    // Modifier le contenu
    public boolean modifierContenu(String nouveauContenu) {

        if (nouveauContenu == null ||
                nouveauContenu.trim().isEmpty()) {
            return false;
        }

        this.contenu = nouveauContenu.trim();

        return true;
    }

    // Ajouter un commentaire
    public void ajouterCommentaire(Commentaire commentaire) {
        if (commentaire != null) {
            commentaires.enfiler(commentaire);
        }
    }

    // Afficher les commentaires
    public void afficherCommentaires() {
        commentaires.afficher();
    }

    // Nombre de commentaires
    public int nombreCommentaires() {
        return commentaires.taille();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getContenu() {
        return contenu;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public FileCommentaires getCommentaires() {
        return commentaires;
    }

    // Affichage de la publication
    @Override
    public String toString() {

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return "Publication #" + id
                + "\nContenu : " + contenu
                + "\nDate : " + date.format(format)
                + "\nNombre de commentaires : "
                + nombreCommentaires();
    }

    // Obtenir le nombre de commentaires
    public int nombreCommentairesDansFile() {
        return commentaires.taille();
    }

    // Consulter un commentaire par sa position
    public Commentaire getCommentaireDansFile(int position) {
        return commentaires.getCommentaire(position);
    }
}
