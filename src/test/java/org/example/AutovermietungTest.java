package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutovermietungTest {
    Autovermietung autovermietung = new Autovermietung();

    @BeforeEach
    void test() {
        autovermietung.fahrzeugHinzufuegen(new AutoKlein(true, "test1", "test1"));
        autovermietung.fahrzeugHinzufuegen(new AutoGross(false, "test2", "test2"));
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
        assertEquals(autovermietung.alleFahrzeuge.getFirst(), autovermietung.sucheNachKennzeichen("test1"));
        assertEquals(autovermietung.alleFahrzeuge.getLast(), autovermietung.sucheNachKennzeichen("test2"));

    }

    @Test
    void toggleRent() {
        autovermietung.setIndex(0);
        autovermietung.toggleRent();
        assertFalse(autovermietung.alleFahrzeuge.getFirst().isRentStatus());
    }
}