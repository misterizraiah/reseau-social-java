import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Commentaire {

    private int id;
    private String contenu;
    private LocalDateTime date;

    // Constructeur
    public Commentaire(int id, String contenu) {
        this.id = id;
        this.contenu = contenu;
        this.date = LocalDateTime.now();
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

    // Affichage du commentaire
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return "Commentaire #" + id
                + " : " + contenu
                + " (" + date.format(format) + ")";
    }
}
