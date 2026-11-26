package org.example;

public class AutoGross extends Fahrzeug implements Versicherbar {
    private final int seats = 6;


    public AutoGross(boolean rentStatus, String kennzeichen, String name) {
        super(rentStatus, kennzeichen, name);
    }


    @Override
    public int berechneMietPreisProTag() {
        return 30 + getSeats() * 5;

    }

    public int getSeats() {
        return seats;
    }

    @Override
    public String getKennzeichen() {
        return kennzeichen;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isRentStatus() {
        return rentStatus;
    }

    @Override
    public void setRentStatus(boolean rentStatus) {
        this.rentStatus = rentStatus;
    }

    @Override
    public double berecheVersicherungsPraemie() {
        return 200 + getSeats() * 0.05;
    }
}
