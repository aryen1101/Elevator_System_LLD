package requests;

import enums.Direction;
import interfaces.Request;

public class InternalRequest implements Request{
    private final int destinationFloor;

    public InternalRequest(int destinationFloor){
        this.destinationFloor = destinationFloor;
    }

    @Override
    public int getDestinationFloor() {
        return this.destinationFloor;
    }

    @Override
    public Direction getDirection() {
        return Direction.NONE;
    }
}