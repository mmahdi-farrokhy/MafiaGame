package mmf.models.roles;

import static mmf.models.Side.MAFIA;

public class SimpleMafia extends Role {

    private static SimpleMafia instance = new SimpleMafia();

    private SimpleMafia() {
        side = MAFIA;
    }

    public static SimpleMafia getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Simple Mafia";
    }

    //    public boolean shoot(Player player) {
//        return player.shoot();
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
