package mmf.models.roles;

import mmf.models.Side;

public class Role {
    protected Side side;
    private PlayerStatus status = PlayerStatus.ALIVE;

    public boolean isDefused() {
        return this.status == PlayerStatus.DEFUSED ||
                this.status == PlayerStatus.SLAUGHTERED;
    }

    public void defuse() {
        this.status = PlayerStatus.DEFUSED;
    }

    public void die() {
        this.status = PlayerStatus.DEAD;
    }

    public boolean isAlive() {
        return this.status == PlayerStatus.ALIVE || this.status == PlayerStatus.SILENCED;
    }

    public void markAsRescued() {
        this.status = PlayerStatus.RESCUED_BY_DOCTOR;
    }

    public void markAsSlaughtered() {
        this.status = PlayerStatus.RESCUED_BY_DOCTOR;
    }


}
