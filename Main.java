
import javax.swing.*;
import java.awt.*;

public class Main {

    // =========================
    // DONNEES PRINCIPALES
    // =========================

    static Graphe graphe = new Graphe();

    static int prochainIdCommentaire = 1;

    // Listes graphiques
    static DefaultListModel<String> modeleUtilisateurs = new DefaultListModel<>();
    static JList<String> listeUtilisateurs = new JList<>(modeleUtilisateurs);

    static DefaultListModel<String> modelePublications = new DefaultListModel<>();
    static JList<String> listePublications = new JList<>(modelePublications);

    static DefaultListModel<String> modeleCommentaires = new DefaultListModel<>();
    static JList<String> listeCommentaires = new JList<>(modeleCommentaires);

    static DefaultListModel<String> modeleRelations = new DefaultListModel<>();
    static JList<String> listeRelations = new JList<>(modeleRelations);

    // Zones de texte
    static JTextArea zoneStatistiques = new JTextArea();
    static JTextArea zoneChemin = new JTextArea();

    // Champs DFS et BFS
    static JTextField champDepart = new JTextField(5);
    static JTextField champArrivee = new JTextField(5);

    // Fenêtre principale
    static JFrame fenetre;

    // =========================
    // PROGRAMME PRINCIPAL
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            fenetre = new JFrame("Gestion d'un réseau social");

            fenetre.setSize(1000, 650);
            fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            fenetre.setLocationRelativeTo(null);
            fenetre.setLayout(new BorderLayout());

            // En-tête
            JLabel titre = new JLabel(
                "GESTION D'UN RESEAU SOCIAL",
                SwingConstants.CENTER
            );

            titre.setFont(new Font("Arial", Font.BOLD, 24));
            titre.setForeground(Color.WHITE);
            titre.setBackground(new Color(35, 45, 65));
            titre.setOpaque(true);
            titre.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

            fenetre.add(titre, BorderLayout.NORTH);

            // Onglets
            JTabbedPane onglets = new JTabbedPane();

            onglets.addTab("Accueil", creerAccueil());
            onglets.addTab("Utilisateurs", creerUtilisateurs());
            onglets.addTab("Publications", creerPublications());
            onglets.addTab("Commentaires", creerCommentaires());
            onglets.addTab("Abonnements", creerAbonnements());
            onglets.addTab("Statistiques", creerStatistiques());
            onglets.addTab("Recherche de chemin", creerRechercheChemin());

            fenetre.add(onglets, BorderLayout.CENTER);

            fenetre.setVisible(true);
        });
    }

    // =========================
    // ACCUEIL
    // =========================

    static JPanel creerAccueil() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 247, 250));

        JLabel bienvenue = new JLabel(
            "<html><center>Bienvenue dans notre application<br>"
            + "de gestion d'un réseau social simplifié.</center></html>"
        );

        bienvenue.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(bienvenue);

        return panel;
    }

    // =========================
    // UTILISATEURS
    // =========================

    static JPanel creerUtilisateurs() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.add(new JScrollPane(listeUtilisateurs), BorderLayout.CENTER);

        JPanel boutons = new JPanel();

        JButton ajouter = new JButton("Ajouter");
        JButton modifier = new JButton("Modifier");
        JButton supprimer = new JButton("Supprimer");
        JButton actualiser = new JButton("Actualiser");

        ajouter.addActionListener(e -> ajouterUtilisateur());
        modifier.addActionListener(e -> modifierUtilisateur());
        supprimer.addActionListener(e -> supprimerUtilisateur());
        actualiser.addActionListener(e -> actualiserListe());

        boutons.add(ajouter);
        boutons.add(modifier);
        boutons.add(supprimer);
        boutons.add(actualiser);

        panel.add(boutons, BorderLayout.SOUTH);

        actualiserListe();

        return panel;
    }

    static void ajouterUtilisateur() {

        String nom = JOptionPane.showInputDialog(
            fenetre, "Nom de l'utilisateur :"
        );

        if (nom == null || nom.trim().isEmpty()) {
            return;
        }

        int id = obtenirProchainId();

        Utilisateur utilisateur = new Utilisateur(id, nom.trim());

        graphe.ajouterUtilisateur(utilisateur);

        actualiserListe();

        JOptionPane.showMessageDialog(
            fenetre, "Utilisateur ajouté avec succès."
        );
    }

    static int obtenirProchainId() {

        int max = 0;

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null && utilisateur.getId() > max) {
                max = utilisateur.getId();
            }
        }

        return max + 1;
    }

    static void actualiserListe() {

        modeleUtilisateurs.clear();

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null) {
                modeleUtilisateurs.addElement(
                    "ID : " + utilisateur.getId()
                    + " | Nom : " + utilisateur.getNom()
                );
            }
        }
    }

    static int obtenirIdSelectionne() {

        String selection = listeUtilisateurs.getSelectedValue();

        if (selection == null) {
            return -1;
        }

        try {
            String partie = selection.split("\\|")[0];
            return Integer.parseInt(partie.replace("ID :", "").trim());

        } catch (Exception e) {
            return -1;
        }
    }

    static void modifierUtilisateur() {

        int id = obtenirIdSelectionne();

        if (id == -1) {
            JOptionPane.showMessageDialog(
                fenetre, "Sélectionnez un utilisateur."
            );
            return;
        }

        String nouveauNom = JOptionPane.showInputDialog(
            fenetre, "Nouveau nom :"
        );

        if (nouveauNom == null || nouveauNom.trim().isEmpty()) {
            return;
        }

        graphe.modifierUtilisateur(id, nouveauNom.trim());

        actualiserListe();

        JOptionPane.showMessageDialog(
            fenetre, "Utilisateur modifié."
        );
    }

    static void supprimerUtilisateur() {

        int id = obtenirIdSelectionne();

        if (id == -1) {
            JOptionPane.showMessageDialog(
                fenetre, "Sélectionnez un utilisateur."
            );
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
            fenetre,
            "Voulez-vous vraiment supprimer cet utilisateur ?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            graphe.supprimerUtilisateur(id);

            actualiserListe();
            actualiserRelations();
            actualiserPublications();

            JOptionPane.showMessageDialog(
                fenetre, "Utilisateur supprimé."
            );
        }
    }

    // =========================
    // RECHERCHE UTILISATEUR
    // =========================

    static Utilisateur chercherUtilisateur(int id) {

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null && utilisateur.getId() == id) {
                return utilisateur;
            }
        }

        return null;
    }

    // =========================
    // PUBLICATIONS
    // =========================

    static JPanel creerPublications() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.add(new JScrollPane(listePublications), BorderLayout.CENTER);

        JPanel boutons = new JPanel();

        JButton ajouter = new JButton("Publier");
        JButton modifier = new JButton("Modifier");
        JButton supprimer = new JButton("Supprimer");
        JButton actualiser = new JButton("Actualiser");

        ajouter.addActionListener(e -> ajouterPublication());
        modifier.addActionListener(e -> modifierPublication());
        supprimer.addActionListener(e -> supprimerPublication());
        actualiser.addActionListener(e -> actualiserPublications());

        boutons.add(ajouter);
        boutons.add(modifier);
        boutons.add(supprimer);
        boutons.add(actualiser);

        panel.add(boutons, BorderLayout.SOUTH);

        actualiserPublications();

        return panel;
    }

    static int obtenirProchainIdPublication() {

        int max = 0;

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null) {

                for (int j = 0; j < utilisateur.nombrePublications(); j++) {

                    Publication publication =
                        utilisateur.getPublications().getPublication(j);

                    if (publication != null && publication.getId() > max) {
                        max = publication.getId();
                    }
                }
            }
        }

        return max + 1;
    }

    static void ajouterPublication() {

        String saisie = JOptionPane.showInputDialog(
            fenetre, "ID de l'auteur :"
        );

        if (saisie == null) {
            return;
        }

        try {

            int idAuteur = Integer.parseInt(saisie.trim());

            Utilisateur utilisateur = chercherUtilisateur(idAuteur);

            if (utilisateur == null) {
                JOptionPane.showMessageDialog(
                    fenetre, "Utilisateur introuvable."
                );
                return;
            }

            String contenu = JOptionPane.showInputDialog(
                fenetre, "Contenu de la publication :"
            );

            if (contenu == null || contenu.trim().isEmpty()) {
                return;
            }

            int idPublication = obtenirProchainIdPublication();

            utilisateur.publier(idPublication, contenu.trim());

            actualiserPublications();

            JOptionPane.showMessageDialog(
                fenetre, "Publication ajoutée."
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                fenetre, "ID invalide."
            );
        }
    }

    static void actualiserPublications() {

        modelePublications.clear();

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null) {

                for (int j = 0; j < utilisateur.nombrePublications(); j++) {

                    Publication publication =
                        utilisateur.getPublications().getPublication(j);

                    if (publication != null) {

                        modelePublications.addElement(
                            "ID : " + publication.getId()
                            + " | Auteur ID : " + utilisateur.getId()
                            + " | " + publication.getContenu()
                        );
                    }
                }
            }
        }
    }

    static int obtenirIdPublicationSelectionnee() {

        String selection = listePublications.getSelectedValue();

        if (selection == null) {
            return -1;
        }

        try {
            String partie = selection.split("\\|")[0];
            return Integer.parseInt(partie.replace("ID :", "").trim());

        } catch (Exception e) {
            return -1;
        }
    }

    static int obtenirAuteurPublicationSelectionnee() {

        String selection = listePublications.getSelectedValue();

        if (selection == null) {
            return -1;
        }

        try {

            String partie = selection.split("\\|")[1];

            return Integer.parseInt(
                partie.replace("Auteur ID :", "").trim()
            );

        } catch (Exception e) {
            return -1;
        }
    }

    static void modifierPublication() {

        int idPublication = obtenirIdPublicationSelectionnee();
        int idAuteur = obtenirAuteurPublicationSelectionnee();

        if (idPublication == -1 || idAuteur == -1) {
            JOptionPane.showMessageDialog(
                fenetre, "Sélectionnez une publication."
            );
            return;
        }

        Utilisateur utilisateur = chercherUtilisateur(idAuteur);

        if (utilisateur == null) {
            return;
        }

        String nouveauContenu = JOptionPane.showInputDialog(
            fenetre, "Nouveau contenu :"
        );

        if (nouveauContenu == null || nouveauContenu.trim().isEmpty()) {
            return;
        }

        utilisateur.modifierPublication(
            idPublication, nouveauContenu.trim()
        );

        actualiserPublications();

        JOptionPane.showMessageDialog(
            fenetre, "Publication modifiée."
        );
    }

    static void supprimerPublication() {

        int idPublication = obtenirIdPublicationSelectionnee();
        int idAuteur = obtenirAuteurPublicationSelectionnee();

        if (idPublication == -1 || idAuteur == -1) {
            JOptionPane.showMessageDialog(
                fenetre, "Sélectionnez une publication."
            );
            return;
        }

        Utilisateur utilisateur = chercherUtilisateur(idAuteur);

        if (utilisateur != null) {

            utilisateur.supprimerPublication(idPublication);

            actualiserPublications();
            modeleCommentaires.clear();

            JOptionPane.showMessageDialog(
                fenetre, "Publication supprimée."
            );
        }
    }

    // =========================
    // COMMENTAIRES
    // =========================

    static JPanel creerCommentaires() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.add(
            new JScrollPane(listeCommentaires),
            BorderLayout.CENTER
        );

        JPanel boutons = new JPanel();

        JButton ajouter = new JButton("Ajouter un commentaire");
        JButton afficher = new JButton("Afficher les commentaires");

        ajouter.addActionListener(e -> ajouterCommentaire());
        afficher.addActionListener(e -> afficherCommentaires());

        boutons.add(ajouter);
        boutons.add(afficher);

        panel.add(boutons, BorderLayout.SOUTH);

        return panel;
    }

    static void ajouterCommentaire() {

        String saisie = JOptionPane.showInputDialog(
            fenetre, "ID de la publication :"
        );

        if (saisie == null) {
            return;
        }

        try {

            int idPublication = Integer.parseInt(saisie.trim());

            Publication publication = chercherPublication(idPublication);

            if (publication == null) {
                JOptionPane.showMessageDialog(
                    fenetre, "Publication introuvable."
                );
                return;
            }

            String contenu = JOptionPane.showInputDialog(
                fenetre, "Votre commentaire :"
            );

            if (contenu == null || contenu.trim().isEmpty()) {
                return;
            }

            Commentaire commentaire = new Commentaire(
                prochainIdCommentaire,
                contenu.trim()
            );

            prochainIdCommentaire++;

            publication.ajouterCommentaire(commentaire);

            chargerCommentaires(publication);

            JOptionPane.showMessageDialog(
                fenetre, "Commentaire ajouté."
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                fenetre, "ID invalide."
            );
        }
    }

    static Publication chercherPublication(int id) {

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null) {

                Publication publication =
                    utilisateur.rechercherPublication(id);

                if (publication != null) {
                    return publication;
                }
            }
        }

        return null;
    }

    static void afficherCommentaires() {

        int idPublication = obtenirIdPublicationSelectionneePourCommentaire();

        if (idPublication == -1) {

            String saisie = JOptionPane.showInputDialog(
                fenetre, "ID de la publication :"
            );

            if (saisie == null) {
                return;
            }

            try {
                idPublication = Integer.parseInt(saisie.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    fenetre, "ID invalide."
                );
                return;
            }
        }

        Publication publication = chercherPublication(idPublication);

        if (publication == null) {
            JOptionPane.showMessageDialog(
                fenetre, "Publication introuvable."
            );
            return;
        }

        chargerCommentaires(publication);
    }

    static int obtenirIdPublicationSelectionneePourCommentaire() {
        return obtenirIdPublicationSelectionnee();
    }

    static void chargerCommentaires(Publication publication) {

        modeleCommentaires.clear();

        if (publication == null) {
            return;
        }

        for (int i = 0;
             i < publication.nombreCommentairesDansFile();
             i++) {

            Commentaire commentaire =
                publication.getCommentaireDansFile(i);

            if (commentaire != null) {
                modeleCommentaires.addElement(commentaire.toString());
            }
        }
    }

    // =========================
    // ABONNEMENTS
    // =========================

    static JPanel creerAbonnements() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.add(
            new JScrollPane(listeRelations),
            BorderLayout.CENTER
        );

        JPanel boutons = new JPanel();

        JButton suivre = new JButton("Suivre");
        JButton nePlusSuivre = new JButton("Ne plus suivre");
        JButton abonnements = new JButton("Voir abonnements");
        JButton abonnes = new JButton("Voir abonnés");

        suivre.addActionListener(e -> abonnerUtilisateur());
        nePlusSuivre.addActionListener(e -> desabonnerUtilisateur());

        abonnements.addActionListener(
            e -> afficherAbonnementsUtilisateur()
        );

        abonnes.addActionListener(
            e -> afficherAbonnesUtilisateur()
        );

        boutons.add(suivre);
        boutons.add(nePlusSuivre);
        boutons.add(abonnements);
        boutons.add(abonnes);

        panel.add(boutons, BorderLayout.SOUTH);

        return panel;
    }

    static void abonnerUtilisateur() {

        try {

            int idAbonne = Integer.parseInt(
                JOptionPane.showInputDialog(
                    fenetre, "ID de l'utilisateur qui suit :"
                )
            );

            int idCible = Integer.parseInt(
                JOptionPane.showInputDialog(
                    fenetre, "ID de l'utilisateur à suivre :"
                )
            );

            graphe.abonner(idAbonne, idCible);

            actualiserRelations();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                fenetre, "Veuillez saisir des IDs valides."
            );
        }
    }

    static void desabonnerUtilisateur() {

        try {

            int idAbonne = Integer.parseInt(
                JOptionPane.showInputDialog(
                    fenetre, "ID de l'utilisateur :"
                )
            );

            int idCible = Integer.parseInt(
                JOptionPane.showInputDialog(
                    fenetre, "ID de l'utilisateur à ne plus suivre :"
                )
            );

            graphe.desabonner(idAbonne, idCible);

            actualiserRelations();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                fenetre, "Veuillez saisir des IDs valides."
            );
        }
    }

    static void afficherAbonnementsUtilisateur() {

        try {

            int id = Integer.parseInt(
                JOptionPane.showInputDialog(
                    fenetre, "ID de l'utilisateur :"
                )
            );

            modeleRelations.clear();

            modeleRelations.addElement(
                "Abonnements de l'utilisateur " + id
            );

            graphe.afficherAbonnements(id);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                fenetre, "ID invalide."
            );
        }
    }

    static void afficherAbonnesUtilisateur() {

        try {

            int id = Integer.parseInt(
                JOptionPane.showInputDialog(
                    fenetre, "ID de l'utilisateur :"
                )
            );

            modeleRelations.clear();

            modeleRelations.addElement(
                "Abonnés de l'utilisateur " + id
            );

            graphe.afficherAbonnes(id);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                fenetre, "ID invalide."
            );
        }
    }

    static void actualiserRelations() {

        modeleRelations.clear();

        for (int i = 0; i < graphe.nombreUtilisateurs(); i++) {

            Utilisateur utilisateur = graphe.getUtilisateurParPosition(i);

            if (utilisateur != null) {

                modeleRelations.addElement(
                    "Utilisateur : " + utilisateur.getNom()
                    + " | Abonnements : "
                    + graphe.nombreAbonnements(utilisateur.getId())
                    + " | Abonnés : "
                    + graphe.nombreAbonnes(utilisateur.getId())
                );
            }
        }
    }

    // =========================
    // STATISTIQUES
    // =========================

    static JPanel creerStatistiques() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        zoneStatistiques.setEditable(false);
        zoneStatistiques.setFont(new Font("Monospaced", Font.PLAIN, 15));

        panel.add(
            new JScrollPane(zoneStatistiques),
            BorderLayout.CENTER
        );

        JButton actualiser = new JButton("Actualiser les statistiques");

        actualiser.addActionListener(e -> actualiserStatistiques());

        panel.add(actualiser, BorderLayout.SOUTH);

        actualiserStatistiques();

        return panel;
    }

    static void actualiserStatistiques() {

        Statistiques statistiques = new Statistiques(graphe);

        zoneStatistiques.setText(
            statistiques.genererStatistiques()
        );
    }

    // =========================
    // RECHERCHE DFS ET BFS
    // =========================

    static JPanel creerRechercheChemin() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel formulaire = new JPanel();

        formulaire.add(new JLabel("ID de départ :"));
        formulaire.add(champDepart);

        formulaire.add(new JLabel("ID d'arrivée :"));
        formulaire.add(champArrivee);

        JButton dfs = new JButton("Recherche DFS");
        JButton bfs = new JButton("Recherche BFS");

        dfs.addActionListener(e -> rechercherDFS());
        bfs.addActionListener(e -> rechercherBFS());

        formulaire.add(dfs);
        formulaire.add(bfs);

        zoneChemin.setEditable(false);
        zoneChemin.setFont(new Font("Monospaced", Font.PLAIN, 15));

        panel.add(formulaire, BorderLayout.NORTH);
        panel.add(new JScrollPane(zoneChemin), BorderLayout.CENTER);

        return panel;
    }

    static void rechercherDFS() {

        try {

            int depart = Integer.parseInt(champDepart.getText().trim());
            int arrivee = Integer.parseInt(champArrivee.getText().trim());

            String resultat = graphe.DFS(depart, arrivee);

            zoneChemin.setText(resultat);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                fenetre, "Veuillez saisir deux IDs valides."
            );
        }
    }

    static void rechercherBFS() {

        try {

            int depart = Integer.parseInt(champDepart.getText().trim());
            int arrivee = Integer.parseInt(champArrivee.getText().trim());

            String resultat = graphe.BFS(depart, arrivee);

            zoneChemin.setText(resultat);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                fenetre, "Veuillez saisir deux IDs valides."
            );
        }
    }
}
