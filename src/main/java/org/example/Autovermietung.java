package org.example;

import java.util.ArrayList;

public class Autovermietung {
    private int index;

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    ArrayList<Fahrzeug> alleFahrzeuge = new ArrayList<>();
    public void fahrzeugHinzufuegen(Fahrzeug fahrzeug) {
        alleFahrzeuge.add(fahrzeug);
    }
    public void alleFahrzeugeAnzeigen() {
        System.out.println("=== Liste aller Fahrzeuge ===");
        for (int i = 0; i < alleFahrzeuge.size(); i++) {
            Fahrzeug current = alleFahrzeuge.get(i);
            String name = current.getName();
            String kennzeichen = current.getKennzeichen();
            int seats = current.getSeats();
            boolean rentStatus = current.isRentStatus();
            double preis = current.berechneMietPreisProTag();
            double praemie = current.berechneVersicherungsPraemie();

            System.out.printf("%s. Name: %-15s Kennzeichen: %-15s Sitzplätze: %-8s Tagesmietpreis: %.2f %-12s Versicherungsprämie: %.2f %-12s Rent Status: %-12s\n", i + 1, name, kennzeichen, seats, preis, "Fr.", praemie, "Fr.", rentStatus);

        }

    }
    public boolean pruefeObFahrzeugVermietet(Fahrzeug fahrzeug) {
        return fahrzeug.isRentStatus();

    }
    public Fahrzeug sucheNachKennzeichen(String kennzeichen) {
        for (int i = 0; i < alleFahrzeuge.size(); i++) {
            Fahrzeug current = alleFahrzeuge.get(i);
            if (kennzeichen.equals(current.getKennzeichen())) {
                setIndex(i);
                return current;
            }
        }
        System.out.println("Dieses Kennzeichen ist nicht vorhanden!");
        return null;
    }
    public void toggleRent() {
        boolean rentStatus = alleFahrzeuge.get(getIndex()).isRentStatus();
        alleFahrzeuge.get(getIndex()).setRentStatus(!rentStatus);
    }

}
