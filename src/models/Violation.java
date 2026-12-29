package models;

public abstract class Violation {

    private Vehicle vehicle;
    private String place;

    public Violation(Vehicle vehicle, String place) {
        this.vehicle = vehicle;
        this.place = place;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getPlace() {
        return place;
    }

    public abstract String getType();

    public abstract int calculateFine();
}
