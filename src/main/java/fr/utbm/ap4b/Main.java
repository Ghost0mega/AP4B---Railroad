package fr.utbm.ap4b;

import fr.utbm.ap4b.board.Ligne;
import fr.utbm.ap4b.board.Plateau;
import fr.utbm.ap4b.io.PlateauLoader;

public class Main {
    public static void main(String[] args) throws Exception {
        Plateau plateau = PlateauLoader.chargerDepuisRessource("/plateau-neutre.json");

        System.out.println("Lieux :");
        plateau.getLieux().forEach(System.out::println);

        System.out.println("\nLignes :");
        for (Ligne ligne : plateau.getLignes()) {
            System.out.println(ligne);
        }
    }
}