package components;

import enums.Direction;
import interfaces.Button;
import interfaces.Dispatcher;
import requests.ExternalRequest;

public class HallButton implements Button {

    private boolean pressed = false;
    private final int floorNumber;
    private final Direction direction;
    private final Dispatcher dispatcher;

    public HallButton(int floorNumber, Direction direction, Dispatcher dispatcher) {
        this.floorNumber = floorNumber;
        this.direction = direction;
        this.dispatcher = dispatcher;
    }

    @Override
    public void press() {
        if (!pressed) {
            pressed = true;
            System.out.println("Floor " + floorNumber + " " + direction + " button pressed.");
            dispatcher.submitExternalRequest(new ExternalRequest(floorNumber, direction));

        }
    }

    public void reset() {
        pressed = false;
    }
}
