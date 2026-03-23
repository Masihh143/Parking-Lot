package parking;

import parking.enums.SlotType;
import parking.model.*;
import parking.pricing.RateConfig;
import parking.service.SlotAllocator;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingLot {

    private final List<Level> levels;
    private final List<EntryGate> gates;
    private final RateConfig rateConfig;
    private final SlotAllocator allocator;

    public ParkingLot(List<Level> levels, List<EntryGate> gates,
            RateConfig rateConfig, SlotAllocator allocator) {
        this.levels = levels;
        this.gates = gates;
        this.rateConfig = rateConfig;
        this.allocator = allocator;
    }

    public ParkingTicket park(Vehicle vehicle, LocalDateTime entryTime,
            SlotType requestedSlotType, String gateId) {
        ParkingSlot slot = allocator.allocate(levels, vehicle, requestedSlotType, gateId);

        if (slot == null) {
            throw new IllegalStateException(
                    "No available slot for vehicle: " + vehicle.getRegistrationNumber());
        }

        return new ParkingTicket(vehicle, slot, entryTime);
    }

    public Bill exit(ParkingTicket ticket, LocalDateTime exitTime) {
        long minutes = ChronoUnit.MINUTES.between(ticket.getEntryTime(), exitTime);
        double hours = Math.ceil(minutes / 60.0);
        double amount = rateConfig.getRate(ticket.getSlotType()) * hours;

        ticket.getSlot().free();

        return new Bill(ticket, exitTime, hours, amount);
    }

    public Map<SlotType, Long> status() {
        return levels.stream()
                .flatMap(level -> level.getSlots().stream())
                .filter(slot -> !slot.isOccupied())
                .collect(Collectors.groupingBy(ParkingSlot::getSlotType, Collectors.counting()));
    }
}
