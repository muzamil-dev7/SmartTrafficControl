package Models;

import java.awt.Color;

public class Bike extends Vehicle {

    public Bike(String plate, String owner) {
        super(plate, owner);
    }

    @Override
    public String getType() {
        return "Bike";
    }

    @Override
    public Color getColour() {
        return Color.ORANGE;
    }

    @Override
    public int getSpeedLimit() {
        return 50;
    }
}
