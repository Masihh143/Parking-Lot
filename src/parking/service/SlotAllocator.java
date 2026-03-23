package parking.service;

import parking.enums.SlotType;
import parking.model.Level;
import parking.model.ParkingSlot;
import parking.model.Vehicle;
import java.util.List;

public interface SlotAllocator {
    ParkingSlot allocate(List<Level> levels, Vehicle vehicle,
            SlotType requestedSlotType, String gateId);
}
