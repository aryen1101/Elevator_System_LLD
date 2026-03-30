package components;

import interfaces.Button;
import requests.InternalRequest;

public class FloorButton implements Button {

    private boolean pressed = false;
    private final int floorNumber;
    private final int maxFloors;
    private final ElevatorCar elevator;

    public FloorButton(int floorNumber, int maxFloors, ElevatorCar elevator) {
        this.floorNumber = floorNumber;
        this.maxFloors = maxFloors;
        this.elevator = elevator;
    }

    @Override
    public void press() {
        if (floorNumber < 1 || floorNumber > maxFloors) {
            System.out.println("Invalid floor: " + floorNumber);
            return;
        }
        if (!pressed) {
            pressed = true;
            System.out.println("PANEL -> Floor " + floorNumber + " button is pressed.");
            elevator.addInternalRequest(new InternalRequest(floorNumber));
        }
    }

    public void reset() {
        this.pressed = false;
    }

}