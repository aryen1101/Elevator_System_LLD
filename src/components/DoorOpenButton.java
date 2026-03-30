package components;

import interfaces.Button;

public class DoorOpenButton implements Button{
    private final Door door;
    public DoorOpenButton(Door door){
        this.door = door;
    }

    @Override
    public void press() {
        door.openDoor();
    }
    
}
