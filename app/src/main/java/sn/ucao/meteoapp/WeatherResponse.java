package sn.ucao.meteoapp;

import com.google.gson.annotations.SerializedName;

public class WeatherResponse {
    @SerializedName("success")
    private boolean success;

    @SerializedName("region") // Ajouté: Correspond à "region" dans le JSON
    private String region;

    @SerializedName("temperatures") // CORRIGÉ: Doit correspondre à la clé "temperatures" dans le JSON
    private WeatherData data; // Vous gardez le nom 'data' et le type WeatherData

    @SerializedName("available_days") // Ajouté: Correspond à "available_days" dans le JSON
    private int availableDays;

    @SerializedName("message")
    private String message;

    // --- Getters ---
    public boolean isSuccess() {
        return success;
    }

    public String getRegion() { // Getter ajouté
        return region;
    }

    public WeatherData getData() { // Getter existant, assurez-vous qu'il est correct
        return data;
    }

    public int getAvailableDays() { // Getter ajouté
        return availableDays;
    }

    public String getMessage() {
        return message;
    }

    // --- Setters ---
    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setRegion(String region) { // Setter ajouté
        this.region = region;
    }

    public void setData(WeatherData data) { // Setter existant, assurez-vous qu'il est correct
        this.data = data;
    }

    public void setAvailableDays(int availableDays) { // Setter ajouté
        this.availableDays = availableDays;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}