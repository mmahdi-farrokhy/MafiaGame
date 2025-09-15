package mmf;

import mmf.exceptions.DuplicatedPlayerException;
import mmf.models.Phase;
import mmf.models.Player;
import mmf.models.roles.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import static mmf.models.Phase.BLIND_DAY;
import static mmf.models.Phase.BLIND_NIGHT;

public class Game {
    private static int MAFIA_NIGHT_TIME = 180 * 1000;

    private static Phase currentPhase;
    private static Scanner scanner = new Scanner(System.in);
    private static final int NUMBER_OF_PLAYERS = 11;
    private static List<Player> players;
    private static List<Role> roles = List.of(
            PabloEscobar.getInstance(),
            Blanco.getInstance(),
            Juan.getInstance(),
            OfficerMartinez.getInstance(),
            GeneralBonaparte.getInstance(),
            Moreno.getInstance(),
            DoctorBrigitte.getInstance(),
            Chaplin.getInstance(),
            SimpleCitizen.getInstance(),
            SimpleCitizen.getInstance(),
            Churchill.getInstance()
    );

    private static List<Player> citizens;
    private static List<Player> mafias;
    private static Player churchill;

    public static void main(String[] args) {
        // get players from the user
        players = getPlayers();

        // assign a role to each player
        Collections.shuffle(players);
        Collections.shuffle(roles);

        int roleIndex = 0;
        for (Player player : players) {
            player.setRole(roles.get(roleIndex++));
        }

        // create citizens team
        citizens = createCitizensTeam();

        // create mafia team
        mafias = createMafiaTeam();

        // create independent team
        churchill = createIndependentTeam();

        // select first seat and sort the players
        List<Player> deck = arrangeDeck();

        // blind day starts
        currentPhase = BLIND_DAY;

        // each player talks for 60 seconds
        for (Player player : deck) {
            player.talk(60);
        }

        // bind night starts
        currentPhase = BLIND_NIGHT;

        // chaplin saves one player from changing dna or being bought
        Player chaplin = getCitizenByRole("Chaplin");
        chaplin.wakeUp();

        String targetPlayerName = getPlayerName();
        Player unchangablePlayer = getPlayerByName(targetPlayerName);
        chaplin.useNightAbility(unchangablePlayer);

        for (Player player : mafias) {
            player.wakeUp();
        }

        sleep(MAFIA_NIGHT_TIME);

        for (Player player : mafias) {
            player.sleep();
        }

        sleep(2000);
    }

    private static String getPlayerName() {
        String targetPlayerName = scanner.nextLine();
        if (targetPlayerName == null || targetPlayerName.trim().isEmpty()) {
            throw new RuntimeException("Invalid player name");
        }
        return targetPlayerName;
    }

    private static void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static Player createIndependentTeam() {
        return players.stream().filter(Player::isIndependent).findFirst().get();
    }

    private static List<Player> createMafiaTeam() {
        return players.stream().filter(Player::isMafia).toList();
    }

    private static List<Player> createCitizensTeam() {
        return players.stream().filter(Player::isCitizen).toList();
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

    public static List<Player> arrangeDeck() {
        String targetPlayerName = getPlayerName();

        Player firstSeat = getPlayerByName(targetPlayerName);

        int firstSeatIndex = players.indexOf(firstSeat);
        if (firstSeatIndex == -1) {
            throw new IllegalArgumentException("Player not found: " + firstSeat.getName());
        }

        List<Player> deck = new ArrayList<>();
        deck.addAll(players.subList(firstSeatIndex, players.size()));
        deck.addAll(players.subList(0, firstSeatIndex));
        return deck;
    }

    private static Player getPlayerByName(String targetPlayerName) {
        return players
                .stream()
                .filter(player -> player.getName().equals(targetPlayerName))
                .findFirst()
                .get();
    }

    private static Player getCitizenByRole(String roleName) {
        return citizens
                .stream()
                .filter(player -> player.getRoleName().equals(roleName))
                .findFirst()
                .get();
    }
}
