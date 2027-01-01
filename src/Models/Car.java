package Models;

import java.awt.Color;

public class Car extends Vehicle {

    public Car(String plate, String owner) {
        super(plate, owner);
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public Color getColour() {
        return Color.CYAN;
    }

    @Override
    public int getSpeedLimit() {
        return 60;
    }
}
