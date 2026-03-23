package parking.model;

import parking.enums.SlotType;
import java.util.Map;

public class ParkingSlot {
    private final String slotId;
    private final SlotType slotType;
    private final Map<String, Integer> distFromGate;
    private boolean isOccupied;

    public ParkingSlot(String slotId, SlotType slotType, Map<String, Integer> distFromGate) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.distFromGate = distFromGate;
        this.isOccupied = false;
    }

    public void occupy() {
        this.isOccupied = true;
    }

    public void free() {
        this.isOccupied = false;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public String getSlotId() {
        return slotId;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public int getDistanceFromGate(String gateId) {
        return distFromGate.getOrDefault(gateId, Integer.MAX_VALUE);
    }
}
