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

            System.out.printf("%s. Name: %-20s Kennzeichen: %-20s Sitzplätze: %-8s Remt Status %-10s\n", i + 1, name, kennzeichen, seats, rentStatus);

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
