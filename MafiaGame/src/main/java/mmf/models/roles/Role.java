package mmf.models.roles;

import mmf.models.Player;
import mmf.models.Side;

public abstract class Role {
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

    @Override
    public String toString() {
        return getClass().getSimpleName() + " from side " + side;
    }

    public boolean isCitizen() {
        return side == Side.CITIZEN;
    }

    public boolean isMafia() {
        return side == Side.MAFIA;
    }

    public boolean isIndependent() {
        return side == Side.INDEPENDENT;
    }

    public void wakeUp() {
        System.out.println("Waking up role " + roleName());
    }

    public abstract String roleName();

    public void sleep() {
        System.out.println("Sleeping role " + roleName());
    }

    public abstract void useNightAbility(Player targetPlayer);
}
