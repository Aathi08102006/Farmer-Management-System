package src.service;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;

import src.irrigation.*;
import src.model.*;

public class WaterSlotService {

    ArrayList<Farmer> farmers = new ArrayList<>();
    ArrayList<Field> fields = new ArrayList<>();
    ArrayList<WaterSlot> slots = new ArrayList<>();
    ArrayList<WeatherAlert> alerts = new ArrayList<>();
    ArrayList<CreditTransaction> transactions = new ArrayList<>();

    int slotCounter = 1000;

    double canalLimit = 10000;

    // ADD FARMER

    public void addFarmer(int id, String name) {
        
        farmers.add(new Farmer(id, name));
        System.out.println("Farmer added successfully!");
    }

// ADD FIELD

    public void addField(int fieldId, int farmerId,
                         String cropName, int priority,
                         int moisture, int days, String type) {

        boolean found = false;

        for (Farmer f : farmers) {
            if (f.farmerId == farmerId) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Farmer not found!");
            return;
        }

        Crop crop = new Crop(cropName, priority);

        Field field = new Field(
            fieldId, farmerId, crop,
            moisture, days, type
        );

        fields.add(field);

        System.out.println("Field added successfully!");
    }

    // FIND FIELD

    public Field findField(int id) {

        for (Field f : fields) {

            if (f.fieldId == id) {
                return f;
            }
        }

        return null;
    }

    // FIND FARMER

    public Farmer findFarmer(int id) {

        for (Farmer f : farmers) {

            if (f.farmerId == id) {
                return f;
            }
        }

        return null;
    }

    // CALCULATE WATER

    public double calculateWater(Field field, int hours) {

        Irrigation irrigation;

        if (field.irrigationType.equalsIgnoreCase("drip")) {

            irrigation = new DripIrrigation();

        } else if (field.irrigationType.equalsIgnoreCase("sprinkler")) {

            irrigation = new SprinklerIrrigation();

        } else {

            irrigation = new FloodIrrigation();
        }

        return irrigation.calculateWater(hours);
    }

    // CHECK OVERLAPPING SLOTS

    public boolean isOverlapping(LocalDate date,
                                 LocalTime start,
                                 LocalTime end) {

        for (WaterSlot s : slots) {

            if (s.date.equals(date) &&
                s.status.equals("BOOKED")) {

                if (start.isBefore(s.endTime) &&
                    end.isAfter(s.startTime)) {

                    return true;
                }
            }
        }

        return false;
    }

    // CALCULATE DAILY WATER

    public double getDailyWater(LocalDate date) {

        double total = 0;

        for (WaterSlot s : slots) {

            if (s.date.equals(date) &&
                s.status.equals("BOOKED")) {

                total += s.waterAmount;
            }
        }

        return total;
    }

    // REQUEST WATER SLOT

    public void requestSlot(int fieldId, int hours,
                            LocalDate date, LocalTime start) {

        Field field = findField(fieldId);

        if (field == null) {
            System.out.println("Field not found!");
            return;
        }

        if (hours <= 0) {
            System.out.println("Invalid hours!");
            return;
        }

        if (alerts.size() > 0) {

            for (WeatherAlert a : alerts) {

                if (a.date.equals(date)) {
                    System.out.println("Rain alert! Slot cannot be booked.");
                    return;
                }
            }
        }

        LocalTime end = start.plusHours(hours);

        if (isOverlapping(date, start, end)) {

            System.out.println("Slot already occupied!");
            return;
        }

        double water = calculateWater(field, hours);

        double used = getDailyWater(date);

        if (used + water > canalLimit) {

            System.out.println("Daily canal water limit exceeded!");
            return;
        }

        slotCounter++;

        WaterSlot slot = new WaterSlot(
            slotCounter,
            fieldId,
            field.farmerId,
            date,
            start,
            end,
            water
        );

        slots.add(slot);

        System.out.println("Water slot booked successfully!");
        System.out.println("Slot ID: " + slotCounter);
        System.out.println("Water required: " + water + " litres");
    }

    // RAIN ALERT

    public void rainAlert(LocalDate date) {

        alerts.add(new WeatherAlert(date, "RAIN"));

        System.out.println("Rain alert received!");

        for (WaterSlot s : slots) {

            if (s.date.equals(date) &&
                s.status.equals("BOOKED")) {

                s.date = s.date.plusDays(1);

                System.out.println(
                    "Slot " + s.slotId + " postponed to " + s.date
                );
            }
        }
    }

    // TRANSFER CREDITS

    public void transferCredit(int from, int to, int points) {

        Farmer sender = findFarmer(from);
        Farmer receiver = findFarmer(to);

        if (sender == null || receiver == null) {

            System.out.println("Farmer not found!");
            return;
        }

        if (points <= 0 || sender.credits < points) {

            System.out.println("Insufficient credits or invalid points!");
            return;
        }

        sender.credits -= points;
        receiver.credits += points;

        transactions.add(
            new CreditTransaction(from, to, points)
        );

        System.out.println("Credits transferred successfully!");
    }

    // SHOW SCHEDULE

    public void showSchedule(LocalDate date) {

        System.out.println("\nWATER SCHEDULE: " + date);

        for (WaterSlot s : slots) {

            if (s.date.equals(date) &&
                s.status.equals("BOOKED")) {

                System.out.println(
                    "Slot ID: " + s.slotId +
                    " | Field: " + s.fieldId +
                    " | Farmer: " + s.farmerId +
                    " | Time: " + s.startTime +
                    " - " + s.endTime +
                    " | Water: " + s.waterAmount
                );
            }
        }

        System.out.println(
            "Total water used: " + getDailyWater(date) +
            " / " + canalLimit
        );
    }

    // EMERGENCY WATER

    public void emergencyWater(int fieldId) {

        Field emergencyField = findField(fieldId);

        if (emergencyField == null) {
            System.out.println("Field not found!");
            return;
        }

        if (emergencyField.soilMoisture > 20 &&
            emergencyField.daysSinceLastWater < 7) {

            System.out.println("Field is not in emergency condition!");
            return;
        }

        WaterSlot displaced = null;

        // Find a normal slot with the lowest priority.

        for (WaterSlot s : slots) {

            if (s.status.equals("BOOKED")) {

                Field existingField = findField(s.fieldId);

                if (existingField != null &&
                    existingField.crop.priority <
                    emergencyField.crop.priority) {

                    if (displaced == null) {
                        displaced = s;
                    } else {

                        Field previous = findField(displaced.fieldId);

                        if (existingField.crop.priority <
                            previous.crop.priority) {

                            displaced = s;
                        }
                    }
                }
            }
        }

        if (displaced == null) {

            System.out.println("No suitable slot available to move!");
            return;
        }

        Farmer affectedFarmer = findFarmer(displaced.farmerId);

        // Move normal slot to next day.

        displaced.date = displaced.date.plusDays(1);

        // Compensate farmer.

        affectedFarmer.credits += 10;

        emergencyField.crop.priority = 3;

        System.out.println("Emergency water allocated!");
        System.out.println("Normal slot postponed.");
        System.out.println("Affected farmer received 10 credits.");
    }
}