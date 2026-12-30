package src.irrigation;

public class DripIrrigation implements Irrigation {

    public double calculateWater(int hours) {

        return hours * 500;
    }
}