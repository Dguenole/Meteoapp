package sn.ucao.meteoapp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path; // Pour les paramètres de chemin d'URL

public interface ApiService {
    @GET("regions") // Supposition basée sur la structure API standard.
    Call<RegionsResponse> getRegions();
    // Endpoint pour obtenir les températures d'une région spécifique
    @GET("temperatures/{regionName}")
    Call<WeatherResponse> getWeatherData(@Path("regionName") String regionName);
}