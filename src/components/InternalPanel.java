package components;

import enums.Direction;
import interfaces.Button;
import java.util.HashMap;
import java.util.Map;

public class InternalPanel {

    private final Map<Integer, FloorButton> floorButtons = new HashMap<>();

    private final Button emergencyButton;
    private final Button doorOpenButton;
    private final Button doorCloseButton;
    private final Display display;

    public InternalPanel(int maxFloors, ElevatorCar elevator, Door door, WeightSensor weightSensor) {
        for (int i = 1; i <= maxFloors; i++) {
            floorButtons.put(i, new FloorButton(i, maxFloors, elevator));
        }
        this.emergencyButton = new EmergencyButton(elevator);
        this.doorOpenButton = new DoorOpenButton(door);
        this.doorCloseButton = new DoorCloseButton(door, weightSensor);
        this.display = new Display();
    }

    public void pressFloor(int floor) {
        if (floorButtons.containsKey(floor)) {
            floorButtons.get(floor).press();
        }
    }

    public void resetFloor(int floor) {
        if (floorButtons.containsKey(floor)) {
            floorButtons.get(floor).reset();
        }
    }

    public void pressAlarm() {
        emergencyButton.press();
    }

    public void pressOpenDoor() {
        doorOpenButton.press();
    }

    public void pressCloseDoor() {
        doorCloseButton.press();
    }

    public void updateDisplay(int currentFloor, Direction currentDir) {
        System.out.print("INTERNAL PANEL | ");
        display.update(currentFloor, currentDir);
    }

}