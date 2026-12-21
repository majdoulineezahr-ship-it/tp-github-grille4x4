public class Joueur {
    private final String nom;
    private final char symbole;
    private int score;
    public Joueur(String nom, char symbole) { this.nom = nom; this.symbole = symbole; this.score = 0; }
    public String getNom() { return nom; }
    public char getSymbole() { return symbole; }
    public int getScore() { return score; }
    public void ajouterPoint() { this.score++; }
}
