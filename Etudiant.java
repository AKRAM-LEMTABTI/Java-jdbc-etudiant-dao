public class Etudiant {

    private int id;
    private String nom;
    private double note;
    private String filiere;

    public Etudiant(int id, String nom, double note, String filiere) {
        this.id = id;
        this.nom = nom;
        this.note = note;
        this.filiere = filiere;
    }

    public Etudiant(String nom, double note, String filiere) {
        this.nom = nom;
        this.note = note;
        this.filiere = filiere;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public double getNote() { return note; }
    public String getFiliere() { return filiere; }

    public void setNote(double note) { this.note = note; }

    @Override
    public String toString() {
        return id + " | " + nom + " | " + note + " | " + filiere;
    }
}
