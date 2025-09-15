package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.CITIZEN;

public class GeneralBonaparte extends Role {

    private static GeneralBonaparte instance = new GeneralBonaparte();

    private GeneralBonaparte() {
        side = CITIZEN;
    }

    public static GeneralBonaparte getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "General Bonaparte";
    }


    //    public boolean deal(Player player) {
//        if (this.isDefused) {
//            return false;
//        }
//
//        player.getGeneralDeal();
//        return player.isCitizen();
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
