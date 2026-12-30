package src.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class WaterSlot {

    public int slotId;
    public int fieldId;
    public int farmerId;

    public LocalDate date;

    public LocalTime startTime;
    public LocalTime endTime;

    public double waterAmount;

    public String status;

    public WaterSlot(int slotId, int fieldId, int farmerId,
                     LocalDate date, LocalTime startTime,
                     LocalTime endTime, double waterAmount) {

        this.slotId = slotId;
        this.fieldId = fieldId;
        this.farmerId = farmerId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.waterAmount = waterAmount;

        this.status = "BOOKED";
    }
}