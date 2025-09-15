package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.MAFIA;

public class Blanco extends Role {
    private static Blanco instance = new Blanco();

    private Blanco() {
        side = MAFIA;
    }

    public static Blanco getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Blanco";
    }

    //    public boolean shoot(Player player) {
//        return player.shoot();
//    }
//
//    public boolean recruit(Player player) {
//        if (isDefused) {
//            isDefused = false;
//            return false;
//        }
//
//        return player.recruit();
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
