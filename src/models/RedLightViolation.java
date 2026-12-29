package models;

public class RedLightViolation extends Violation {

    public RedLightViolation(Vehicle vehicle, String place) {
        super(vehicle, place);
    }

    @Override
    public String getType() {
        return "Red Light";
    }

    @Override
    public int calculateFine() {
        return 2000;
    }
}
