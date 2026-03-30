package controller;

import components.ElevatorCar;
import components.ExternalPanel;
import enums.Direction;
import interfaces.Dispatcher;
import java.util.*;
import requests.ExternalRequest;

public class ElevatorController implements Dispatcher {

    private static final double DEFAULT_MAX_WEIGHT = 800.0;

    private final List<ElevatorCar> elevators = new ArrayList<>();
    private final Map<Integer, ExternalPanel> floorPanels = new HashMap<>();
    private final Queue<ExternalRequest> pendingRequests = new LinkedList<>();

    public ElevatorController(int numElevators, int maxFloors) {
        for (int i = 1; i <= numElevators; i++) {
            elevators.add(new ElevatorCar(i, maxFloors, DEFAULT_MAX_WEIGHT, this));
        }
        for (int i = 1; i <= maxFloors; i++) {
            floorPanels.put(i, new ExternalPanel(i, maxFloors, this));
        }
    }

    public List<ElevatorCar> getElevators() {
        return Collections.unmodifiableList(elevators);
    }

    public Map<Integer, ExternalPanel> getFloorPanels() {
        return Collections.unmodifiableMap(floorPanels);
    }

    @Override
    public void submitExternalRequest(ExternalRequest request) {
        System.out.println("Call Received: Floor " + request.getSourceFloor() + " going " + request.getDirection());
        assignElevator(request);
    }

    @Override
    public void handleEmergency(int elevatorId) {
        System.out.println("Dispatching building security to Elevator " + elevatorId + "!");
    }

    private void assignElevator(ExternalRequest request) {
        ElevatorCar car = null;
        int minDistance = Integer.MAX_VALUE;

        for (ElevatorCar ec : elevators) {
            if (!ec.isAvailable()) {
                continue;
            }

            int distance = Math.abs(ec.getCurrentFloor() - request.getSourceFloor());

            boolean movingTowards = (ec.getDirection() == Direction.UP && ec.getCurrentFloor() <= request.getSourceFloor() && request.getDirection() == Direction.UP)
                    || (ec.getDirection() == Direction.DOWN && ec.getCurrentFloor() >= request.getSourceFloor() && request.getDirection() == Direction.DOWN);

            if (ec.isIdle() || movingTowards) {
                if (distance < minDistance) {
                    minDistance = distance;
                    car = ec;
                }
            }
        }

        if (car != null) {
            car.addExternalRequest(request);
        } else {
            pendingRequests.add(request);
        }
    }

    public void step() {
        for (ElevatorCar e : elevators) {
            e.move();

            for (ExternalPanel panel : floorPanels.values()) {
                panel.updateDisplay(e.getCurrentFloor(), e.getDirection());
            }

            if (e.isIdle() || e.getDirection() == Direction.NONE) {
                floorPanels.get(e.getCurrentFloor()).resetUp();
                floorPanels.get(e.getCurrentFloor()).resetDown();
            }
        }

        int size = pendingRequests.size();
        for (int i = 0; i < size; i++) {
            assignElevator(pendingRequests.poll());
        }
    }
}
