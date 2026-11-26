package org.example;

public class AutoKlein extends Fahrzeug {


    public AutoKlein(int seats, boolean rentStatus, String brand, int maxSpeed, int basePrice) {
        super(seats, rentStatus, brand, maxSpeed, basePrice);
    }
    @Override
    public int berechneMietPreisProTag() {
        return 30 * seats

    }


}
