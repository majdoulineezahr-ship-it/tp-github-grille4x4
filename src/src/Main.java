import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Joueur j1 = new Joueur("Joueur 1", 'X'), j2 = new Joueur("Joueur 2", 'O'), courant = j1;
        GrilleJeu g = new GrilleJeu();
        while (true) {
            g.afficher();
            System.out.print(courant.getNom() + " (" + courant.getSymbole() + ") ligne col : ");
            if (!sc.hasNextInt()) { sc.next(); continue; }
            int l = sc.nextInt(), c = sc.nextInt();
            if (!g.placerJeton(l, c, courant.getSymbole())) { System.out.println("Coup invalide."); continue; }
            if (g.aAlignement(courant.getSymbole())) { courant.ajouterPoint(); g.afficher(); System.out.println("Victoire de " + courant.getNom() + " !"); break; }
            if (g.estPleine()) { g.afficher(); System.out.println("Match nul."); break; }
            courant = (courant == j1) ? j2 : j1;
        }
        sc.close();
    }
}
