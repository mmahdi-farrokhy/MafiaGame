package mmf.phase.observer;

public interface PhasePublisher {
    void addObserver(PhaseObserver observer);

    void removeObserver(PhaseObserver observer);

    void notifyObservers();
}
