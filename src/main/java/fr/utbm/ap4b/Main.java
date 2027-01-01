package fr.utbm.ap4b;

import fr.utbm.ap4b.board.Line;
import fr.utbm.ap4b.board.Board;
import fr.utbm.ap4b.io.BoardLoader;

public class Main {
    public static void main(String[] args) throws Exception {
        Board board = BoardLoader.loadFromResource("/plateau-neutre.json");

        System.out.println("Places:");
        board.getPlaces().forEach(System.out::println);

        System.out.println("\nLines:");
        for (Line line : board.getLines()) {
            System.out.println(line);
        }
    }
}
