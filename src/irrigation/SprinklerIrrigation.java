package src.irrigation;

public class SprinklerIrrigation implements Irrigation {

    public double calculateWater(int hours) {
        return hours * 1000;
    }
}