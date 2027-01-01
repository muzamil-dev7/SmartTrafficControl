
package Models;

import java.awt.Color;

    public class Ambulance extends Vehicle {

        public Ambulance(String plate, String owner) {
            super(plate, owner);
        }

        @Override
        public String getType() {
            return "Ambulance";
        }

        @Override
        public Color getColour() {
            return Color.WHITE;
        }

        @Override
        public int getSpeedLimit() {
            return 120;
        }
    }


