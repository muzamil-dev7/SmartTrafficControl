package Models;

import java.awt.Color;

public class Truck extends Vehicle {

    public Truck(String plate, String owner) {
        super(plate, owner);
    }

    @Override
    public String getType() {
        return "Truck";
    }

    @Override
    public Color getColour() {
        return Color.PINK;
    }

    @Override
    public int getSpeedLimit() {
        return 40;
    }
}
