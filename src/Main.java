package src;

import java.util.Scanner;

import src.service.WaterSlotService;

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        WaterSlotService service = new WaterSlotService();

        while (true) {

            System.out.println("\n===== SMART WATER SHARING SYSTEM =====");
            System.out.println("1. add-farmer");
            System.out.println("2. add-field");
            System.out.println("3. request-slot");
            System.out.println("4. rain-alert");
            System.out.println("5. transfer-credit");
            System.out.println("6. show-schedule");
            System.out.println("7. emergency-water");
            System.out.println("8. Exit");

            System.out.print("\nEnter command: ");

            String command = sc.next();

            switch (command) {

                case "add-farmer":

                    System.out.print("Farmer ID: ");
                    int id = sc.nextInt();

                    System.out.print("Farmer Name: ");
                    String name = sc.next();

                    service.addFarmer(id, name);

                    break;

                case "add-field":

                    System.out.print("Field ID: ");
                    int fid = sc.nextInt();
                    
                    System.out.print("Farmer ID: ");
                    int farmerId = sc.nextInt();

                    System.out.print("Crop Name: ");
                    String crop = sc.next();

                    System.out.print("Priority (1-3): ");
                    int priority = sc.nextInt();

                    System.out.print("Soil Moisture: ");
                    int moisture = sc.nextInt();

                    System.out.print("Days Since Last Water: ");
                    int days = sc.nextInt();

                    System.out.print("Irrigation Type (drip/sprinkler/flood): ");
                    String type = sc.next();

                    service.addField(
                        fid, farmerId, crop,
                        priority, moisture, days, type
                    );

                    break;

                case "request-slot":

                    System.out.print("Field ID: ");
                    int fieldId = sc.nextInt();

                    System.out.print("Hours: ");
                    int hours = sc.nextInt();

                    System.out.print("Date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.next());

                    System.out.print("Start Time (HH:MM): ");
                    LocalTime time = LocalTime.parse(sc.next());

                    service.requestSlot(
                        fieldId, hours, date, time
                    );

                    break;

                case "rain-alert":

                    System.out.print("Rain Date (YYYY-MM-DD): ");
                    LocalDate rainDate = LocalDate.parse(sc.next());

                    service.rainAlert(rainDate);

                    break;

                case "transfer-credit":

                    System.out.print("From Farmer ID: ");
                    int from = sc.nextInt();

                    System.out.print("To Farmer ID: ");
                    int to = sc.nextInt();

                    System.out.print("Points: ");
                    int points = sc.nextInt();

                    service.transferCredit(from, to, points);

                    break;

                case "show-schedule":

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    LocalDate scheduleDate = LocalDate.parse(sc.next());

                    service.showSchedule(scheduleDate);

                    break;

                case "emergency-water":

                    System.out.print("Emergency Field ID: ");
                    int emergencyId = sc.nextInt();          

                    service.emergencyWater(emergencyId);

                    break;

                case "Exit":

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid command!");
            }
        }
    }
}