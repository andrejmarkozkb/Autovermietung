package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Autovermietung autovermietung = new Autovermietung();
        autovermietung.fahrzeugHinzufuegen(new AutoGross(false, "testk", "testk"));
        autovermietung.fahrzeugHinzufuegen(new AutoKlein(true, "testk222", "testk1"));
        autovermietung.fahrzeugHinzufuegen(new AutoGross(true, "testrsg", "testk"));
        autovermietung.fahrzeugHinzufuegen(new AutoKlein(false, "testk123", "testk123"));
        autovermietung.alleFahrzeuge.getFirst().berechneMietPreisProTag();

        Scanner scanner = new Scanner(System.in);
        boolean weiter = true;
        while(weiter) {
            System.out.println("=== Autovermietung Menü ===");
            System.out.println("1) Alle Fahrzeuge anzeigen");
            System.out.println("2) Fahrzeug mieten anhand Kennzeichen");
            System.out.println("3) Fahrzeug zurückgeben anhand Kennzeichen");
            System.out.println("0) Beenden");
            System.out.print("Auswahl: ");

            String eingabe = scanner.nextLine();

            switch (eingabe) {
                case "1": {
                    autovermietung.alleFahrzeugeAnzeigen();
                    break;

                } case "2": {
                    System.out.println("Geben sie das Kennzeichen ein...");
                    String kennzeichen = scanner.nextLine();
                    try {
                        Fahrzeug fahrzeug = autovermietung.sucheNachKennzeichen(kennzeichen);
                        if (!autovermietung.pruefeObFahrzeugVermietet(fahrzeug)) {
                            String name = fahrzeug.getName();
                            autovermietung.toggleRent();
                            System.out.printf("Das Fahrzeug %s wurde erfolgreich gemietet!", name);
                        } else {
                            System.out.println("Dieses Fahrzeug ist schon vermietet!");
                        }
                    } catch (Exception _) {
                    }
                    break;

                } case "3": {
                    System.out.println("Geben sie das Kennzeichen ein...");
                    String kennzeichen = scanner.nextLine();
                    try {
                        Fahrzeug fahrzeug = autovermietung.sucheNachKennzeichen(kennzeichen);
                        if (autovermietung.pruefeObFahrzeugVermietet(fahrzeug)) {
                            String name = fahrzeug.getName();
                            autovermietung.toggleRent();
                            System.out.printf("Das Fahrzeug %s wurde erfolgreich abgegeben!", name);
                        } else {
                            System.out.println("Dieses Fahrzeug ist nicht vermietet!");
                        }
                    } catch (Exception _) {
                    }
                    break;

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
        scanner.close();





    }
}

