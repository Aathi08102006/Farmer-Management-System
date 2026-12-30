package src.model;

public class Farmer {

    public int farmerId;
    public String name;
    public int credits;

    public Farmer(int farmerId, String name) {
        this.farmerId = farmerId;
        this.name = name;
        this.credits = 0;
    }
}
