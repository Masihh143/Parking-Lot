package parking.model;

import parking.enums.SlotType;
import java.util.List;

public interface Vehicle {
    String getVehicleId();

    String getRegistrationNumber();

    List<SlotType> getCompatibleSlotTypes();
}
