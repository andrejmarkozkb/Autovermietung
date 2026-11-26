package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutoTest {
    Fahrzeug autoGross = new AutoGross(false, "", "");
    Fahrzeug autoKlein = new AutoKlein(false, "", "");

    @Test
    void berechneMietPreisProTag() {
        assertEquals(60, autoGross.berechneMietPreisProTag());
        assertEquals(50, autoKlein.berechneMietPreisProTag());
    }

    @Test
    void berechmeVersicherungsPraemie() {
        assertEquals(200.3, autoGross.berechneVersicherungsPraemie());
        assertEquals(200.2, autoKlein.berechneVersicherungsPraemie());

    }
}