package org.example;

public class AutoGross extends Fahrzeug {
    public AutoGross(int seats, boolean rentStatus, String brand, int maxSpeed, int basePrice) {
        super(seats, rentStatus, brand, maxSpeed, basePrice);
    }

    @Override
    void berechneMietPreisProTag() {

    }
}
