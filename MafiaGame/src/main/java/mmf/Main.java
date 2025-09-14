package mmf;

import mmf.exceptions.DuplicatedPlayerException;
import mmf.models.Deck;
import mmf.models.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static final int NUMBER_OF_PLAYERS = 11;

    public static void main(String[] args) {
        List<Player> players = new ArrayList<>();

        while (players.size() < NUMBER_OF_PLAYERS) {
            try {
                String nextPlayer = scanner.nextLine();

                if (nextPlayer == null) {
                    continue;
                }

                nextPlayer = nextPlayer.trim();

                if (nextPlayer.isEmpty()) {
                    throw new RuntimeException("Empty player name");
                }

                if (players.contains(nextPlayer) || players.contains(nextPlayer.toLowerCase())) {
                    throw new DuplicatedPlayerException("Player " + nextPlayer + " is already added to the deck");
                }

                players.add(new Player(nextPlayer));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        Deck deck = new Deck(players);
        deck.setStartingPlayer(1);
        players.get(0).talk(60);
    }
}