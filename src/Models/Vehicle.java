package Models;

import java.awt.Color;

public abstract class Vehicle {

    public static final int KMH_PER_BOX = 40;

    private String plate;
    private String owner;
    private int road;
    private int step;
    private int boxesPerSecond;
    private boolean jumpsRedLight;

    public Vehicle(String plate, String owner) {
        if (plate.trim().isEmpty() || owner.trim().isEmpty() || plate.contains(",") || owner.contains(",")) {
            throw new InvalidDataException("Plate and owner cannot be empty or have a comma");
        }
        this.plate = plate.trim().toUpperCase();
        this.owner = owner.trim();
    }

    public void enterRoad(int road) {
        this.road = road;
        step = 0;
        boxesPerSecond = 1;
        jumpsRedLight = false;
    }

    public abstract String getType();

    public abstract Color getColour();

    public abstract int getSpeedLimit();

    public int getRow(int step) {
        int[] rows = {step, 6, 11 - step, 5};
        return rows[road];
    }

    public int getColumn(int step) {
        int[] columns = {6, 11 - step, 5, step};
        return columns[road];
    }

    public void moveOneBox() {
        step++;
    }

    public int getSpeed() {
        return boxesPerSecond * KMH_PER_BOX;
    }

    public int getBoxesPerSecond() {
        return boxesPerSecond;
    }

    public void setBoxesPerSecond(int boxesPerSecond) {
        this.boxesPerSecond = boxesPerSecond;
    }

    public boolean isJumpingRedLight() {
        return jumpsRedLight;
    }

    public void setJumpsRedLight(boolean jumpsRedLight) {
        this.jumpsRedLight = jumpsRedLight;
    }

    public String getPlate() {
        return plate;
    }

    public String getOwner() {
        return owner;
    }

    public int getRoad() {
        return road;
    }

    public int getStep() {
        return step;
    }

    public String toFileLine() {
        return getType() + "," + plate + "," + owner;
    }

    @Override
    public String toString() {
        return plate + "  |  " + owner + "  |  " + getType() + "  |  Speed limit: " + getSpeedLimit() + " km/h";
    }
}
