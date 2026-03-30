package components;

public class FloorSensor {

    private int currFloor = 1;

    public int getCurrentFloor(){
        return this.currFloor;
    }

    public void updatePosition(int floor){
        this.currFloor = floor;
    }


    
}
