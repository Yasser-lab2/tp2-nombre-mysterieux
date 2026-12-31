package ma.ac.fstm.tp2.modele;

import java.util.concurrent.ThreadLocalRandom;

public class Partie {
    public static final int MIN = 1;
    public static final int MAX = 100;
    public static final int TENTATIVES_MAX = 10;

    public enum Resultat {
        EN_COURS, TROP_PETIT, TROP_GRAND, TROUVE, LIMITE_ATTEINTE
    }

    public record Bilan(int tentatives, Resultat resultat) {
        public boolean terminee() {
            return resultat == Resultat.TROUVE || resultat == Resultat.LIMITE_ATTEINTE;
        }
    }

    private final int nombreSecret = ThreadLocalRandom.current().nextInt(MIN, MAX + 1);
    private Bilan bilan = new Bilan(0, Resultat.EN_COURS);

    public synchronized Bilan getBilan() {
        return bilan;
    }

    public synchronized Bilan jouer(int proposition) {
        if (proposition < MIN || proposition > MAX) {
            throw new IllegalArgumentException("La proposition doit être comprise entre 1 et 100.");
        }
        if (bilan.terminee()) {
            return bilan;
        }

        int tentatives = bilan.tentatives() + 1;
        Resultat resultat;
        if (proposition == nombreSecret) {
            resultat = Resultat.TROUVE;
        } else if (tentatives == TENTATIVES_MAX) {
            resultat = Resultat.LIMITE_ATTEINTE;
        } else {
            resultat = proposition < nombreSecret ? Resultat.TROP_PETIT : Resultat.TROP_GRAND;
        }
        bilan = new Bilan(tentatives, resultat);
        return bilan;
    }
}
