package parking.service;

import parking.enums.SlotType;
import parking.model.Level;
import parking.model.ParkingSlot;
import parking.model.Vehicle;

import java.util.*;

public class NearestSlotAllocator implements SlotAllocator {

    private final Map<String, TreeSet<ParkingSlot>> slotSetByGate;

    public NearestSlotAllocator(List<Level> levels, List<String> gateIds) {
        slotSetByGate = new HashMap<>();

        for (String gateId : gateIds) {
            TreeSet<ParkingSlot> set = new TreeSet<>(
                    Comparator.comparingInt((ParkingSlot s) -> s.getDistanceFromGate(gateId))
                            .thenComparing(ParkingSlot::getSlotId));
            for (Level level : levels) {
                set.addAll(level.getSlots());
            }
            slotSetByGate.put(gateId, set);
        }
    }

    @Override
    public ParkingSlot allocate(List<Level> levels, Vehicle vehicle,
            SlotType requestedSlotType, String gateId) {
        List<SlotType> typesToTry = buildTypePriority(vehicle, requestedSlotType);

        TreeSet<ParkingSlot> set = slotSetByGate.get(gateId);
        if (set == null)
            return null;

        for (SlotType type : typesToTry) {
            for (ParkingSlot slot : set) {
                if (slot.getSlotType() == type && !slot.isOccupied()) {
                    slot.occupy();
                    return slot;
                }
            }
        }
        return null;
    }

    private List<SlotType> buildTypePriority(Vehicle vehicle, SlotType requested) {
        List<SlotType> compatible = vehicle.getCompatibleSlotTypes();
        if (requested == null || !compatible.contains(requested)) {
            return compatible;
        }
        List<SlotType> priority = new ArrayList<>();
        priority.add(requested);
        for (SlotType t : compatible) {
            if (t != requested)
                priority.add(t);
        }
        return priority;
    }
}
