public class GrilleJeu {
    public static final int TAILLE = 4;
    private final char[][] grille = new char[TAILLE][TAILLE];
    public GrilleJeu() { reinitialiser(); }
    public void reinitialiser() { for (int i = 0; i < TAILLE; i++) for (int j = 0; j < TAILLE; j++) grille[i][j] = '.'; }
    public boolean placerJeton(int l, int c, char s) {
        if (l < 0 || l >= TAILLE || c < 0 || c >= TAILLE || grille[l][c] != '.') return false;
        grille[l][c] = s; return true;
    }
    public boolean aAlignement(char s) {
        for (int i = 0; i < TAILLE; i++) {
            boolean lOk = true, cOk = true;
            for (int j = 0; j < TAILLE; j++) { if (grille[i][j] != s) lOk = false; if (grille[j][i] != s) cOk = false; }
            if (lOk || cOk) return true;
        }
        return false;
    }
    public boolean estPleine() {
        for (int i = 0; i < TAILLE; i++) for (int j = 0; j < TAILLE; j++) if (grille[i][j] == '.') return false;
        return true;
    }
    public void afficher() {
        System.out.println("\n  0 1 2 3");
        for (int i = 0; i < TAILLE; i++) { System.out.print(i + " "); for (int j = 0; j < TAILLE; j++) System.out.print(grille[i][j] + " "); System.out.println(); }
    }
}
