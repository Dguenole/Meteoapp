package sn.ucao.meteoapp;


import com.google.gson.annotations.SerializedName;

public class WeatherData {
    @SerializedName("hier")
    private DailyWeather hier;
    @SerializedName("aujourd_hui") // Attention à l'underscore dans le JSON
    private DailyWeather aujourdHui; // Nom de variable Java conventionnel
    @SerializedName("demain")
    private DailyWeather demain;

    // Getters
    public DailyWeather getHier() {
        return hier;
    }

    public DailyWeather getAujourdHui() {
        return aujourdHui;
    }

    public DailyWeather getDemain() {
        return demain;
    }

    // Setters
    public void setHier(DailyWeather hier) {
        this.hier = hier;
    }

    public void setAujourdHui(DailyWeather aujourdHui) {
        this.aujourdHui = aujourdHui;
    }

    public void setDemain(DailyWeather demain) {
        this.demain = demain;
    }
}