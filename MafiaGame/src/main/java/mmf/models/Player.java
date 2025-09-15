package mmf.models;

import mmf.models.roles.Role;

import java.util.Objects;

public class Player {
    private final String name;
    private int talkingDuration = 0;
    private Role role;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    //    private boolean isSaved = false;
//    private boolean hasGun = false;
//    private boolean hasRealGun = false;
//    private boolean isGeneralsDeal = false;

//    public void save() {
//        isSaved = true;
//    }
//
//    public boolean isSavedByDoctor() {
//        return isSaved;
//    }
//
//    public boolean shoot() {
//        return !isSaved;
//    }
//
//    public boolean slaughter(Role role) {
//        boolean result = this.role == role;
//        isDefused = result;
//        return result;
//    }
//
//    public void defuse() {
//        isDefused = true;
//    }
//
//    public boolean recruit() {
//        if (this.role instanceof SimpleCitizen || this.role instanceof Chaplin) {
//            this.role = new SimpleMafia();
//            return true;
//        } else {
//            return false;
//        }
//    }
//
//    public boolean isDoctor() {
//        return this.role instanceof DoctorBrigitte;
//    }
//
//    public void getGun(boolean isReal) {
//        this.hasGun = true;
//        this.hasRealGun = isReal;
//    }
//
//    public boolean isMoreno() {
//        return this.role instanceof Moreno;
//    }
//
//    public void getGeneralDeal() {
//        this.isGeneralsDeal = true;
//    }
//
//    public boolean isCitizen() {
//        return side == Side.CITIZEN;
//    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public void talk(int durationInSeconds) {
        this.talkingDuration = durationInSeconds;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isCitizen() {
        return role.isCitizen();
    }

    public boolean isMafia() {
        return role.isMafia();
    }

    public boolean isIndependent() {
        return role.isIndependent();
    }

    public void wakeUp() {
        role.wakeUp();
    }

    public void sleep() {
        role.sleep();
    }


    public String getRoleName() {
        return role.roleName();
    }

    public void useNightAbility(Player targetPlayer) {
        role.useNightAbility(targetPlayer);
    }
}
