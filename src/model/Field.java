package src.model;

public class Field {

    public int fieldId;
    public int farmerId;
    public Crop crop;

    public int soilMoisture;
    public int daysSinceLastWater;

    public String irrigationType;

    public Field(int fieldId, int farmerId, Crop crop,
                 int soilMoisture, int days, String irrigationType) {

        this.fieldId = fieldId;
        this.farmerId = farmerId;
        this.crop = crop;
        this.soilMoisture = soilMoisture;
        this.daysSinceLastWater = days;
        this.irrigationType = irrigationType;
    }
}
