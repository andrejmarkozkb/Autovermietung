package org.example;

public abstract class Fahrzeug {
    private int seats;
    private boolean rentStatus;
    private String brand;
    private int maxSpeed;
    private int basePrice = 30;

    abstract int berechneMietPreisProTag();

    public Fahrzeug(int seats, boolean rentStatus, String brand, int maxSpeed, int basePrice) {
        this.seats = seats;
        this.rentStatus = rentStatus;
        this.brand = brand;
        this.maxSpeed = maxSpeed;
    }
}
