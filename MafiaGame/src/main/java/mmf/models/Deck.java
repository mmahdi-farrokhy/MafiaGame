package mmf.models;

import mmf.models.roles.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static mmf.models.Phase.BLIND_DAY;

public class Deck {
    private final List<Player> players;
    private final Map<Player, Role> cards = new HashMap<>();
    private Phase phase;
    private Player startingPlayer;

    public Deck(List<Player> players) {
        this.players = players;
        Collections.shuffle(this.players);

        cards.put(this.players.get(0), PabloEscobar.getInstance());
        cards.put(this.players.get(1), Blanco.getInstance());
        cards.put(this.players.get(2), Juan.getInstance());
        cards.put(this.players.get(3), OfficerMartinez.getInstance());
        cards.put(this.players.get(4), GeneralBonaparte.getInstance());
        cards.put(this.players.get(5), Moreno.getInstance());
        cards.put(this.players.get(6), DoctorBrigitte.getInstance());
        cards.put(this.players.get(7), Chaplin.getInstance());
        cards.put(this.players.get(8), SimpleCitizen.getInstance());
        cards.put(this.players.get(9), SimpleCitizen.getInstance());
        cards.put(this.players.get(10), Churchill.getInstance());

        this.phase = BLIND_DAY;
    }

    public void setStartingPlayer(int startingPlayerSeat) {
        this.startingPlayer = players.get(startingPlayerSeat);
    }
}
