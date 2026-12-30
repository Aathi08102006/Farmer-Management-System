package src.irrigation;

public class FloodIrrigation implements Irrigation {

    public double calculateWater(int hours) {

        return hours * 2000;
    }
}
