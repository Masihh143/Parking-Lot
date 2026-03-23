package parking.model;

import java.time.LocalDateTime;

public class Bill {
    private final ParkingTicket ticket;
    private final LocalDateTime exitTime;
    private final double durationHours;
    private final double totalAmount;

    public Bill(ParkingTicket ticket, LocalDateTime exitTime,
            double durationHours, double totalAmount) {
        this.ticket = ticket;
        this.exitTime = exitTime;
        this.durationHours = durationHours;
        this.totalAmount = totalAmount;
    }

    public ParkingTicket getTicket() {
        return ticket;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getDurationHours() {
        return durationHours;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return String.format(
                "Bill{ticketId=%s, vehicle=%s, slotId=%s, slotType=%s, duration=%.2fh, amount=%.2f}",
                ticket.getTicketId(),
                ticket.getVehicle().getRegistrationNumber(),
                ticket.getSlot().getSlotId(),
                ticket.getSlotType(),
                durationHours,
                totalAmount);
    }
}
