package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Autovermietung autovermietung = new Autovermietung();
        Scanner scanner = new Scanner(System.in);
        boolean weiter = true;
        while(weiter) {
            System.out.println("=== Autovermietung Menü===");
            System.out.println("1) Alle Fahrzeuge anzeigen");
            System.out.println("2) Fahrzeug mieten anhand Kennzeichen");
            System.out.println("3) Fahrzeug zurückgeben anhand Kennzeichen");
            System.out.println("0) Beenden");
            System.out.print("Auswahl: ");

            String eingabe = scanner.nextLine();

            switch (eingabe) {
                case "1": {

                } case "2": {

                } case "3": {

                } case "0": {
                    weiter = false;
                    System.out.println("Programm wird beendet");
                    break;
                }
                default:
                    System.out.println("Ungültige Eingabe, bitte erneut versuchen.");
                    break;
            }
            System.out.println();

        }
        scanner.close();+
    }
}

