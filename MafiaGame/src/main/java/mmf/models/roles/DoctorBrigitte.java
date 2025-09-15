package mmf.models.roles;

import mmf.models.Player;

import static mmf.models.Side.CITIZEN;

public class DoctorBrigitte extends Role {
    private static DoctorBrigitte instance = new DoctorBrigitte();
    private boolean hasSavedHimselfInFirstNight = false;

    private DoctorBrigitte() {
        side = CITIZEN;
    }

    public static DoctorBrigitte getInstance() {
        return instance;
    }

    @Override
    protected String roleName() {
        return "Doctor Brigitte";
    }

    //    public boolean save(Player player, int nightNumber) {
//        if (isDefused) {
//            return false;
//        }
//
//        if (nightNumber == 1) {
//            if (player.isDoctor()) {
//                hasSavedHimselfInFirstNight = true;
//            }
//
//            player.save();
//            return true;
//        } else if (nightNumber == 2) {
//            if (player.isDoctor() && hasSavedHimselfInFirstNight) {
//                return false;
//            } else {
//                player.save();
//                return true;
//            }
//        } else {
//            player.save();
//            return true;
//        }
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
