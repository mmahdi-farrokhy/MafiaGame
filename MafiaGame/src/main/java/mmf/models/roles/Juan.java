package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.MAFIA;

public class Juan extends Role {

    private static Juan instance = new Juan();

    private Juan() {
        side = MAFIA;
    }

    public static Juan getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Juan";
    }

    //    public void defuse() {
//        isDefused = true;
//    }
//
//    public boolean shoot(Player player) {
//        return player.shoot();
//    }
//
//    public void defuse(Player player) {
//        if (isDefused) {
//            isDefused = false;
//            return;
//        }
//
//        player.defuse();
//    }
//
//    public void getSaved() {
//        isSavedByDoctor = true;
//    }
//
//    public boolean getShot() {
//        return !isSavedByDoctor;
//    }
}
