import components.ElevatorCar;
import controller.ElevatorController;

public class Main {

    public static void main(String[] args) {

        ElevatorController controller = new ElevatorController(2, 3);
        ElevatorCar car1 = controller.getElevators().get(0);
        ElevatorCar car2 = controller.getElevators().get(1);

        controller.getFloorPanels().get(2).pressUp();
        controller.step();
        controller.step();

        car1.passengerEnters(70);
        car1.getPanel().pressFloor(3);
        controller.step();

        car1.passengerExits(70);
        System.out.println("Car 1: passenger exited on floor 3.");

        controller.getFloorPanels().get(3).pressDown();
        controller.step();
        controller.step();

        car2.passengerEnters(80);
        car2.getPanel().pressFloor(1);
        controller.step();
        controller.step();

        car2.passengerExits(80);
        System.out.println("Car 2: passenger exited on floor 1.");
    }
}