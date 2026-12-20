package com.dclic.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionne_deux_entiers() {
        assertEquals(5, calc.additionner(2, 3));
    }

    @Test
    void soustrait_deux_entiers() {
        assertEquals(-1, calc.soustraire(2, 3));
    }

    @Test
    void multiplie_deux_entiers() {
        assertEquals(12, calc.multiplier(3, 4));
    }

    @Test
    void divise_deux_entiers() {
        assertEquals(2.5, calc.diviser(5, 2), 1e-9);
    }

    @Test
    void refuse_la_division_par_zero() {
        assertThrows(IllegalArgumentException.class, () -> calc.diviser(1, 0));
    }

    @Test
    void calcule_le_prix_TTC() {
        assertEquals(1180, calc.prixTTC(1000, 18));
    }
}
