package mmf.phase.observer;

import mmf.models.ElClasico;

public interface PhaseObserver {
    void onPhaseCompleted(ElClasico elClasico);
}
