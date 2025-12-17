package sn.ucao.meteoapp;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // Attention: Utilisez l'URL de base de votre API.
    // Si l'API n'est pas sur localhost:8000, vous devrez la modifier ici.
    // Pour un émulateur Android accédant à une API locale sur votre machine,
    // utilisez généralement l'adresse IP 10.0.2.2 (pour la redirection localhost de l'émulateur).
    // Si c'est votre propre téléphone connecté par USB, utilisez l'adresse IP de votre PC sur le réseau local.
    private static final String BASE_URL = "https://ucao.openumeric.com/api/"; // N'oubliez pas le '/' final

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create()) // Pour la conversion JSON avec Gson
                    .build();
        }
        return retrofit;
    }

    // Méthode pour obtenir une instance de notre interface ApiService
    public static ApiService getApiService() {
        return getClient().create(ApiService.class);
    }
}