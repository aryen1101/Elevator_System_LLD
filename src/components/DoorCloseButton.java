package components;

import interfaces.Button;

public class DoorCloseButton implements Button {

    private final Door door;
    private final WeightSensor sensor;

    public DoorCloseButton(Door door, WeightSensor sensor) {
        this.door = door;
        this.sensor = sensor;
    }

    @Override
    public void press() {
        door.closeDoor(sensor);
    }

}
