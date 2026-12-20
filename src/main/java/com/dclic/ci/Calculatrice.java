package com.dclic.ci;

/** Petite calculatrice servant de support au TP d'intégration continue. */
public class Calculatrice {

    public int additionner(int a, int b) {
        return a + b;
    }

    public int soustraire(int a, int b) {
        return a - b;
    }

    public int multiplier(int a, int b) {
        return a * b;
    }

    public double diviser(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return (double) a / b;
    }

    /** Prix TTC arrondi au franc, à partir d'un prix HT et d'un taux en % (ex. 18). */
    public long prixTTC(long prixHT, int tauxTVA) {
        return Math.round(prixHT * (1 + tauxTVA / 100.0));
    }
}
