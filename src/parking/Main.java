package parking;

import parking.enums.SlotType;
import parking.model.*;
import parking.pricing.RateConfig;
import parking.service.NearestSlotAllocator;

import java.time.LocalDateTime;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        EntryGate gateA = new EntryGate("GATE_A");
        EntryGate gateB = new EntryGate("GATE_B");
        List<EntryGate> gates = List.of(gateA, gateB);

        ParkingSlot s1 = new ParkingSlot("S1", SlotType.SMALL, Map.of("GATE_A", 1, "GATE_B", 5));
        ParkingSlot s2 = new ParkingSlot("S2", SlotType.SMALL, Map.of("GATE_A", 2, "GATE_B", 4));
        ParkingSlot m1 = new ParkingSlot("M1", SlotType.MEDIUM, Map.of("GATE_A", 3, "GATE_B", 3));
        ParkingSlot m2 = new ParkingSlot("M2", SlotType.MEDIUM, Map.of("GATE_A", 4, "GATE_B", 2));
        ParkingSlot l1 = new ParkingSlot("L1", SlotType.LARGE, Map.of("GATE_A", 5, "GATE_B", 1));

        Level level1 = new Level(1, List.of(s1, s2, m1, m2, l1));
        List<Level> levels = List.of(level1);

        RateConfig rates = new RateConfig(Map.of(
                SlotType.SMALL, 20.0,
                SlotType.MEDIUM, 40.0,
                SlotType.LARGE, 80.0));

        List<String> gateIds = List.of("GATE_A", "GATE_B");
        NearestSlotAllocator allocator = new NearestSlotAllocator(levels, gateIds);
        ParkingLot lot = new ParkingLot(levels, gates, rates, allocator);

        System.out.println("=== Status before parking ===");
        lot.status().forEach((type, count) -> System.out.println("  " + type + ": " + count + " available"));

        Vehicle bike = new TwoWheeler("V1", "MH-01-AB-1234");
        LocalDateTime entry1 = LocalDateTime.of(2026, 3, 23, 10, 0);
        ParkingTicket ticket1 = lot.park(bike, entry1, SlotType.SMALL, "GATE_A");
        System.out.println("\n>>> Parked bike: ticket=" + ticket1.getTicketId()
                + ", slot=" + ticket1.getSlot().getSlotId()
                + ", type=" + ticket1.getSlotType());

        Vehicle car = new Car("V2", "MH-02-CD-5678");
        LocalDateTime entry2 = LocalDateTime.of(2026, 3, 23, 10, 15);
        ParkingTicket ticket2 = lot.park(car, entry2, SlotType.MEDIUM, "GATE_B");
        System.out.println(">>> Parked car:  ticket=" + ticket2.getTicketId()
                + ", slot=" + ticket2.getSlot().getSlotId()
                + ", type=" + ticket2.getSlotType());

        Vehicle bus = new Bus("V3", "MH-03-EF-9999");
        LocalDateTime entry3 = LocalDateTime.of(2026, 3, 23, 10, 30);
        ParkingTicket ticket3 = lot.park(bus, entry3, SlotType.LARGE, "GATE_A");
        System.out.println(">>> Parked bus:  ticket=" + ticket3.getTicketId()
                + ", slot=" + ticket3.getSlot().getSlotId()
                + ", type=" + ticket3.getSlotType());

        System.out.println("\n=== Status after parking 3 vehicles ===");
        lot.status().forEach((type, count) -> System.out.println("  " + type + ": " + count + " available"));

        LocalDateTime exit1 = LocalDateTime.of(2026, 3, 23, 11, 30);
        Bill bill1 = lot.exit(ticket1, exit1);
        System.out.println("\n>>> " + bill1);

        LocalDateTime exit2 = LocalDateTime.of(2026, 3, 23, 12, 15);
        Bill bill2 = lot.exit(ticket2, exit2);
        System.out.println(">>> " + bill2);

        System.out.println("\n=== Status after 2 exits ===");
        lot.status().forEach((type, count) -> System.out.println("  " + type + ": " + count + " available"));
    }
}
