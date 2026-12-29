package models;

public class OverSpeedViolation extends Violation {

    public OverSpeedViolation(Vehicle vehicle, String place) {
        super(vehicle, place);
    }

    @Override
    public String getType() {
        return "Over Speed";
    }

    @Override
    public int calculateFine() {
        int extra = getVehicle().getSpeed() - getVehicle().getSpeedLimit();
        return 1000 + extra * 50;
    }
}
