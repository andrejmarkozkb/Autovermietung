package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutovermietungTest {
    Autovermietung autovermietung = new Autovermietung();

    @BeforeEach
    void test() {
        autovermietung.fahrzeugHinzufuegen(new AutoKlein(true, "uwehf", "heufh"));
        autovermietung.fahrzeugHinzufuegen(new AutoGross(false, "uwehf", "heufh"));
    }

    @Test
    void fahrzeugHinzufuegen() {
        assertEquals(2, autovermietung.alleFahrzeuge.size());
    }


    @Test
    void pruefeObFahrzeugVermietet() {
        assertTrue(autovermietung.pruefeObFahrzeugVermietet(autovermietung.alleFahrzeuge.get(0)));
        assertFalse(autovermietung.pruefeObFahrzeugVermietet(autovermietung.alleFahrzeuge.get(1)));

    }

    @Test
    void sucheNachKennzeichen() {
    }

    @Test
    void toggleRent() {
    }
}