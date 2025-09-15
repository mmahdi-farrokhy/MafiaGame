package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.MAFIA;

public class PabloEscobar extends Role {

    private static PabloEscobar instance = new PabloEscobar();

    private PabloEscobar() {
        side = MAFIA;
    }

    public static PabloEscobar getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Pablo Escobar";
    }

    //    public void defuse() {
//        isDefused = true;
//    }
//
//    public boolean shoot(Role role) {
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
//    public boolean getShot() {
//        return false;
//    }
}
