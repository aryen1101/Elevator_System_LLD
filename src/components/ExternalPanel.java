package components;

import enums.Direction;
import interfaces.Dispatcher;

public class ExternalPanel {

    private HallButton upButton;
    private HallButton downButton;
    private final Display display;

    public ExternalPanel(int floorNumber, int maxFloors, Dispatcher dispatcher) {
        if (floorNumber < maxFloors) this.upButton = new HallButton(floorNumber, Direction.UP, dispatcher);
        if (floorNumber > 1) this.downButton = new HallButton(floorNumber, Direction.DOWN, dispatcher);
        this.display = new Display();
    }
    
    public void pressUp() { if (upButton != null) upButton.press(); }
    public void pressDown() { if (downButton != null) downButton.press(); }
    
    public void resetUp() { if (upButton != null) upButton.reset(); }
    public void resetDown() { if (downButton != null) downButton.reset(); }

    public void updateDisplay(int currentElevatorFloor, Direction currentElevatorDir) {
        System.out.print("EXTERNAL PANEL | "); 
        display.update(currentElevatorFloor, currentElevatorDir);
    }

    
}
