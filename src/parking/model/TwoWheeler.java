package parking.model;

import parking.enums.SlotType;
import java.util.List;

public class TwoWheeler implements Vehicle {
    private final String vehicleId;
    private final String registrationNumber;

    public TwoWheeler(String vehicleId, String registrationNumber) {
        this.vehicleId = vehicleId;
        this.registrationNumber = registrationNumber;
    }

    @Override
    public String getVehicleId() {
        return vehicleId;
    }

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public List<SlotType> getCompatibleSlotTypes() {
        return List.of(SlotType.SMALL, SlotType.MEDIUM, SlotType.LARGE);
    }
}
