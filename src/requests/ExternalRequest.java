package requests;

import enums.Direction;
import interfaces.Request;



public class ExternalRequest implements Request {

    private final int sourceFloor;
    private final Direction direction;
    
    public ExternalRequest(int sourceFloor, Direction direction) {
        this.sourceFloor = sourceFloor;
        this.direction = direction;
    }

    public int getSourceFloor() {
        return this.sourceFloor;
    }

    @Override
    public int getDestinationFloor() {
        return this.sourceFloor;
    }

    @Override
    public Direction getDirection() {
        return this.direction;
        
    }
    
}
