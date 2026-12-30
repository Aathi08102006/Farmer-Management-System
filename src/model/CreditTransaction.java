package src.model;

public class CreditTransaction {

    public int fromFarmer;
    public int toFarmer;
    public int points;

    public CreditTransaction(int from, int to, int points) {
        this.fromFarmer = from;
        this.toFarmer = to;
        this.points = points;
    }
}