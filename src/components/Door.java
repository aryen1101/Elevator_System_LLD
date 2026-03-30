package components;

public class Door {

    private boolean isOpen = false;

    public boolean isOpen() {
        return this.isOpen;
    }

    public void openDoor() {

        if (this.isOpen) {
            System.out.println("Door is already opened");
            return;
        }
        this.isOpen = true;
        System.out.println("Door Opened.");
    }

    public boolean closeDoor(WeightSensor sensor) {

        if (!this.isOpen) {
            System.out.println("Door is already closed.");
            return true;
        }
        if (sensor.isOverweight()) {
            System.out.println("Overweight! Current: " + sensor.getCurrentWeight() + "kg. Cannot close doors.");
            return false;
        }
        this.isOpen = false;
        System.out.println("Door Closed.");
        return true;

    }
}
