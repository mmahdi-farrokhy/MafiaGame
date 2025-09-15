package mmf;

import mmf.exceptions.DuplicatedPlayerException;
import mmf.models.ElClasico;
import mmf.models.Player;
import mmf.models.roles.Role;
import mmf.phase.observer.PhaseObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static mmf.models.Phase.BLIND_DAY;

public class Main implements PhaseObserver {
    private static Scanner scanner = new Scanner(System.in);
    private static final int NUMBER_OF_PLAYERS = 11;

    public static void main(String[] args) {
        List<Player> players = getPlayers();

        ElClasico deck = new ElClasico(players);
        for (Map.Entry<Player, Role> card : deck.getCards().entrySet()) {
            System.out.println(card.getKey().getName() + " is " + card.getValue());
        }
        deck.setPhase(BLIND_DAY);
        deck.startPhase();
    }

    @Override
    public void onPhaseCompleted(ElClasico elClasico) {
        elClasico.goToNextPhase();
    }

    private static List<Player> getPlayers() {
        List<Player> players = new ArrayList<>();

        while (players.size() < NUMBER_OF_PLAYERS) {
            try {
                String nextPlayer = scanner.nextLine();

                if (nextPlayer == null) {
                    continue;
                }

                final String playerName = nextPlayer.trim();

                if (playerName.isEmpty()) {
                    throw new RuntimeException("Empty player name");
                }

                boolean playerWithSameNameExists = players.stream().anyMatch(player -> player.getName().equals(playerName));
                boolean playerWithSimilarNameExists = players.stream().anyMatch(player -> player.getName().equals(playerName.toLowerCase()));
                if (playerWithSameNameExists || playerWithSimilarNameExists) {
                    throw new DuplicatedPlayerException("Player " + playerName + " is already added to the deck");
                }

                players.add(new Player(playerName));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        return players;
    }
}
