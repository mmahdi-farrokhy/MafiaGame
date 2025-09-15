package mmf.models;

import lombok.Getter;
import lombok.Setter;
import mmf.models.roles.*;
import mmf.phase.observer.PhaseObserver;
import mmf.phase.observer.PhasePublisher;

import java.util.*;

import static mmf.models.Phase.BLIND_DAY;

public class ElClasico implements PhasePublisher {
    private Set<PhaseObserver> observers = new HashSet<>();
    private final List<Player> players;
    @Getter
    private final Map<Player, Role> cards = new HashMap<>();
    @Setter
    private Phase phase;
    private Player startingPlayer;

    public ElClasico(List<Player> players) {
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

    public void startPhase() {
        phase.start();
    }

    public void goToNextPhase() {
        phase.goToNextPhase();
        phase.start();
    }

    @Override
    public void addObserver(PhaseObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(PhaseObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(observer ->
                observer.onPhaseCompleted(this));
    }
}
