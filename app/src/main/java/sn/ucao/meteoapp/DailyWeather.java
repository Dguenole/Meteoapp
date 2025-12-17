package sn.ucao.meteoapp;

import com.google.gson.annotations.SerializedName;

public class DailyWeather {
    @SerializedName("date")
    private String date;
    @SerializedName("matin")
    private double matin;
    @SerializedName("midi")
    private double midi;
    @SerializedName("soir")
    private double soir;
    @SerializedName("description")
    private String description;

    // Getters
    public String getDate() {
        return date;
    }

    public double getMatin() {
        return matin;
    }

    public double getMidi() {
        return midi;
    }

    public double getSoir() {
        return soir;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setDate(String date) {
        this.date = date;
    }

    public void setMatin(double matin) {
        this.matin = matin;
    }

    public void setMidi(double midi) {
        this.midi = midi;
    }

    public void setSoir(double soir) {
        this.soir = soir;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
