package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.INDEPENDENT;

public class Churchill extends Role {
    private static Churchill instance = new Churchill();
    private Player treaty;
    private boolean isImmortal = false;

    private Churchill() {
        side = INDEPENDENT;
    }

    public static Churchill getInstance() {
        return instance;
    }

    public void setTreaty(Player treaty) {
        this.treaty = treaty;
    }

    @Override
    protected String roleName() {
        return "Churchill";
    }

    //    public void defuse() {
//        isDefused = true;
//    }
//
//    public void becomeImmortal() {
//        isImmortal = true;
//    }
//
//    public boolean shoot(Player player) {
//        return player.shoot();
//    }
//
//    public boolean slaughter(Player player, Role role) {
//        if (isDefused) {
//            isDefused = false;
//            return false;
//        }
//
//        return player.slaughter(role);
//    }
//
//    public void getSaved() {
//        isSavedByDoctor = true;
//    }
//
//    public boolean getShot() {
//        return !isSavedByDoctor && !isImmortal;
//    }
}
