package mmf.models.roles;

import static mmf.models.Side.CITIZEN;

public class SimpleCitizen extends Role {
    private static SimpleCitizen instance = new SimpleCitizen();

    private SimpleCitizen() {
        side = CITIZEN;
    }

    public static SimpleCitizen getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Simple Citizen";
    }
}
