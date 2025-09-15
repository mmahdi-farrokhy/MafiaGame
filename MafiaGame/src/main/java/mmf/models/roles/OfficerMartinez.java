package mmf.models.roles;

import static mmf.models.Side.CITIZEN;

public class OfficerMartinez extends Role {
    private static OfficerMartinez instance = new OfficerMartinez();

    private OfficerMartinez() {
        side = CITIZEN;
    }

    public static OfficerMartinez getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Officer Martinez";
    }
}
