package parking.model;

import parking.enums.SlotType;
import java.util.List;
import java.util.stream.Collectors;

public class Level {
    private final int levelId;
    private final List<ParkingSlot> slots;

    public Level(int levelId, List<ParkingSlot> slots) {
        this.levelId = levelId;
        this.slots = slots;
    }

    public int getLevelId() {
        return levelId;
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }

    public List<ParkingSlot> getAvailableSlots(SlotType type) {
        return slots.stream()
                .filter(s -> s.getSlotType() == type && !s.isOccupied())
                .collect(Collectors.toList());
    }
}
