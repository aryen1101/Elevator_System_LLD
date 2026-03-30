package components;

import enums.Direction;
import enums.ElevatorState;
import interfaces.Dispatcher;
import java.util.Collections;
import java.util.TreeSet;
import requests.ExternalRequest;
import requests.InternalRequest;

public class ElevatorCar {

    private final int id;
    private Direction direction = Direction.NONE;
    private ElevatorState state = ElevatorState.IDLE;
    private final Dispatcher dispatcher;

    private final TreeSet<Integer> upStops = new TreeSet<>();
    private final TreeSet<Integer> downStops = new TreeSet<>(Collections.reverseOrder());

    private final WeightSensor weightSensor;
    private final FloorSensor floorSensor = new FloorSensor();
    private final Door door = new Door();
    private final int maxFloors;

    private final InternalPanel panel;

    public ElevatorCar(int id, int maxFloors, double maxWeight , Dispatcher dispatcher) {
        this.id = id;
        this.maxFloors = maxFloors;
        this.dispatcher = dispatcher;
        this.weightSensor = new WeightSensor(maxWeight);
        this.panel = new InternalPanel(maxFloors, this, this.door, this.weightSensor);
    }

    public int getId() {
        return this.id;
    }

    public InternalPanel getPanel() {
        return this.panel;
    }
    public boolean isIdle() {
        return this.state == ElevatorState.IDLE;
    }

    public boolean isAvailable() {
        return this.state != ElevatorState.EMERGENCY && this.state != ElevatorState.MAINTENANCE;
    }

    public Direction getDirection() {
        return this.direction;
    }

    public int getCurrentFloor() {
        return this.floorSensor.getCurrentFloor();
    }

    public void passengerEnters(double weight) {
        weightSensor.updateWeight(weight);
    }

    public void passengerExits(double weight) {
        weightSensor.updateWeight(-weight);
    }

    public void addExternalRequest(ExternalRequest request) {
        int source = request.getSourceFloor();
        int current = this.getCurrentFloor();
 
        if (source == current) {
            this.door.openDoor();
            return;
        }
 
        if (source > current) {
            upStops.add(source);
        } else {
            downStops.add(source);
        }
        updateDirection();
    }

     public void addInternalRequest(InternalRequest request) {
        int dest = request.getDestinationFloor();
        int current = this.getCurrentFloor();
 
        if (dest < 1 || dest > maxFloors) {
            System.out.println("Elevator " + id + ": invalid floor " + dest + " (max " + maxFloors + ")");
            return;
        }
        if (dest == current) {
            this.door.openDoor();
            return;
        }
 
        if (dest > current) {
            upStops.add(dest);
        } else {
            downStops.add(dest);
        }
        updateDirection();
    }

    private void updateDirection() {
        if (state == ElevatorState.IDLE) {
            if (!upStops.isEmpty()) {
                direction = Direction.UP;
                state = ElevatorState.MOVING;
            } else if (!downStops.isEmpty()) {
                direction = Direction.DOWN;
                state = ElevatorState.MOVING;
            }
        }
    }

    public void triggerEmergency() {
        System.out.println("EMERGENCY in Elevator " + this.id);
        this.state = ElevatorState.EMERGENCY;
        this.direction = Direction.NONE;
        this.upStops.clear();
        this.downStops.clear();
        this.door.openDoor();

        this.dispatcher.handleEmergency(id);
    }

    public void move() {
        if (!isAvailable() || state == ElevatorState.IDLE) {
            return;
        }

        if (door.isOpen()) {
            if (!door.closeDoor(weightSensor)) {
                state = ElevatorState.IDLE;
                return;
            }
        }

        state = ElevatorState.MOVING;

        int current = floorSensor.getCurrentFloor();
        floorSensor.updatePosition(direction == Direction.UP ? current + 1 : current - 1);

        System.out.println("Elevator " + id + " moving... Floor " + floorSensor.getCurrentFloor());
        panel.updateDisplay(floorSensor.getCurrentFloor(), direction);

        processStops();
    }

    private void processStops() {
        int current = this.floorSensor.getCurrentFloor();
        boolean stopped = false;

        if (this.direction == Direction.UP && upStops.contains(current)) {
            upStops.remove(current);
            stopped = true;
        } else if (this.direction == Direction.DOWN && downStops.contains(current)) {
            downStops.remove(current);
            stopped = true;
        }

        if (stopped) {
            System.out.println("Elevator " + id + " arrived at floor " + current);
            this.door.openDoor();
            this.panel.resetFloor(current);
            this.state = ElevatorState.IDLE;
        }

        if (this.upStops.isEmpty() && this.downStops.isEmpty()) {
            this.state = ElevatorState.IDLE;
            this.direction = Direction.NONE;
        } else if (this.direction == Direction.UP && this.upStops.isEmpty()) {
            this.direction = Direction.DOWN;
            this.state = ElevatorState.MOVING;
        } else if (this.direction == Direction.DOWN && this.downStops.isEmpty()) {
            this.direction = Direction.UP;
            this.state = ElevatorState.MOVING;
        }
    }
}
