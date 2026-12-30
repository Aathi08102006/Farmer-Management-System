package src.model;

import java.time.LocalDate;

public class WeatherAlert {

    public LocalDate date;
    public String alertType;

    public WeatherAlert(LocalDate date, String alertType) {
        this.date = date;
        this.alertType = alertType;
    }
}