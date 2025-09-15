package mmf.models.roles;

import static mmf.models.Side.CITIZEN;

public class Chaplin extends Role {
    private static Chaplin instance = new Chaplin();

    private Chaplin() {
        side = CITIZEN;
    }

    public static Chaplin getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Chaplin";
    }
}
