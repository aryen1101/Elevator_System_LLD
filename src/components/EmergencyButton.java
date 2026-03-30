package components;

import interfaces.Button;

public class EmergencyButton implements Button {

    private final ElevatorCar elevator;

    public EmergencyButton(ElevatorCar elevator) {
        this.elevator = elevator;
    }

    @Override
    public void press() {
        elevator.triggerEmergency();
    }

}
