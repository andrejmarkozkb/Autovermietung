package org.example;

public abstract class Fahrzeug implements Versicherbar {
    boolean rentStatus;
    final String kennzeichen;
    final String name;

    abstract int berechneMietPreisProTag();

    public Fahrzeug(boolean rentStatus, String kennzeichen, String name) {
        this.rentStatus = rentStatus;
        this.kennzeichen = kennzeichen;
        this.name = name;
    }
    abstract boolean isRentStatus();
    abstract void setRentStatus(boolean rentStatus);
    abstract String getKennzeichen();
    abstract String getName();
    abstract int getSeats();
}
