package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.CITIZEN;

public class Moreno extends Role {
    private static Moreno instance = new Moreno();
    private boolean hasRealGun = true;

    private Moreno() {
        side = CITIZEN;
    }

    public static Moreno getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Moreno";
    }

    //    public boolean equipWithGun(Player player, boolean isReal) {
//        if (!hasRealGun) {
//            return false;
//        }
//
//        if (isReal && player.isMoreno()) {
//            return false;
//        }
//
//        if (this.isDefused) {
//            return false;
//        }
//
//        player.getGun(isReal);
//        return true;
//
//        return false;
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
