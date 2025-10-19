/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn1.question1.accommodation.area;

/**
 *
 * @author Yoga
 */
import java.util.Arrays;

public abstract class AccommodationArea {
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public AccommodationArea() {
        this.occupants = 0;
        Arrays.fill(lights, false);
    }

    public abstract String getName();

    public void addOccupants(int n) {
        this.occupants += n;
    }

    public void removeOccupants(int n) {
        if (this.occupants - n < 0) {
            System.out.println("Error: Cannot have negative occupants. Occupants set to 0.");
            this.occupants = 0;
        } else {
            this.occupants -= n;
        }
    }

    public void switchOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
        } else {
            System.out.println("Error: Invalid light number. Please choose 1, 2, or 3.");
        }
    }

    public void switchOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
        } else {
            System.out.println("Error: Invalid light number. Please choose 1, 2, or 3.");
        }
    }

    public String getStatus() {
        return "Area: " + getName() + "\nOccupants: " + occupants + "\nLights: " + getLightStatus();
    }

    private String getLightStatus() {
        StringBuilder status = new StringBuilder();
        for (int i = 0; i < lights.length; i++) {
            status.append("Light ").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF").append("\n");
        }
        return status.toString();
    }
}
