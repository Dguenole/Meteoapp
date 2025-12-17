package sn.ucao.meteoapp;// Assurez-vous que c'est votre package réel

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;
import android.widget.ProgressBar; // Pour un indicateur de chargement

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_REGION_NAME = "region_name"; // Clé pour passer le nom de la région

    private TextView textViewRegionTitle;

    // TextViews pour les prévisions de Hier
    private TextView textViewDateHier, textViewMatinHier, textViewMidiHier, textViewSoirHier, textViewDescriptionHier;
    // TextViews pour les prévisions d'Aujourd'hui
    private TextView textViewDateAujourdhui, textViewMatinAujourdhui, textViewMidiAujourdhui, textViewSoirAujourdhui, textViewDescriptionAujourdhui;
    // TextViews pour les prévisions de Demain
    private TextView textViewDateDemain, textViewMatinDemain, textViewMidiDemain, textViewSoirDemain, textViewDescriptionDemain;

    private ApiService apiService;
    private String currentRegionName;
    private ProgressBar progressBar; // Pour afficher le chargement

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather_details);

        // Initialiser les vues
        textViewRegionTitle = findViewById(R.id.textViewRegionTitle);

        textViewDateHier = findViewById(R.id.textViewDateHier);
        textViewMatinHier = findViewById(R.id.textViewMatinHier);
        textViewMidiHier = findViewById(R.id.textViewMidiHier);
        textViewSoirHier = findViewById(R.id.textViewSoirHier);
        textViewDescriptionHier = findViewById(R.id.textViewDescriptionHier);

        textViewDateAujourdhui = findViewById(R.id.textViewDateAujourdhui);
        textViewMatinAujourdhui = findViewById(R.id.textViewMatinAujourdhui);
        textViewMidiAujourdhui = findViewById(R.id.textViewMidiAujourdhui);
        textViewSoirAujourdhui = findViewById(R.id.textViewSoirAujourdhui);
        textViewDescriptionAujourdhui = findViewById(R.id.textViewDescriptionAujourdhui);

        textViewDateDemain = findViewById(R.id.textViewDateDemain);
        textViewMatinDemain = findViewById(R.id.textViewMatinDemain);
        textViewMidiDemain = findViewById(R.id.textViewMidiDemain);
        textViewSoirDemain = findViewById(R.id.textViewSoirDemain);
        textViewDescriptionDemain = findViewById(R.id.textViewDescriptionDemain);

        // Ajoutez une ProgressBar au layout si vous le souhaitez, sinon commentez cette ligne
        // progressBar = findViewById(R.id.progressBarLoading); // Nécessite d'ajouter une ProgressBar dans activity_weather_details.xml

        // Récupérer le nom de la région passé par l'Intent
        if (getIntent().hasExtra(EXTRA_REGION_NAME)) {
            currentRegionName = getIntent().getStringExtra(EXTRA_REGION_NAME);
            textViewRegionTitle.setText("Températures pour " + currentRegionName);
            // Initialiser l'ApiService
            apiService = ApiClient.getApiService();
            // Charger les données météo pour cette région
            loadWeatherData(currentRegionName);
        } else {
            Toast.makeText(this, "Aucune région sélectionnée.", Toast.LENGTH_SHORT).show();
            finish(); // Ferme cette activité si aucune région n'est passée
        }
    }

    private void loadWeatherData(String regionName) {
        // Optionnel: Afficher un indicateur de chargement
        // if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        apiService.getWeatherData(regionName).enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                // Optionnel: Cacher l'indicateur de chargement
                // if (progressBar != null) progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    WeatherResponse weatherResponse = response.body();
                    if (weatherResponse.isSuccess() && weatherResponse.getData() != null) {
                        // Mettre à jour l'UI avec les données
                        displayWeatherData(weatherResponse.getData());
                        Toast.makeText(WeatherDetailsActivity.this, weatherResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    } else {
                        // Gérer les erreurs spécifiques de l'API (ex: région non trouvée)
                        String errorMessage = weatherResponse.getMessage() != null ? weatherResponse.getMessage() : "Données météo non disponibles.";
                        Toast.makeText(WeatherDetailsActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                        // Optionnel: Revenir en arrière ou afficher un état d'erreur
                        // finish();
                    }
                } else {
                    // Gérer les réponses HTTP non réussies (404, 500, etc.)
                    Toast.makeText(WeatherDetailsActivity.this, "Erreur de récupération météo: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                // Optionnel: Cacher l'indicateur de chargement
                // if (progressBar != null) progressBar.setVisibility(View.GONE);
                // Gérer les erreurs réseau
                Toast.makeText(WeatherDetailsActivity.this, "Erreur réseau météo: " + t.getMessage(), Toast.LENGTH_LONG).show();
                t.printStackTrace(); // Pour le débogage
            }
        });
    }

    private void displayWeatherData(WeatherData data) {
        // Afficher les données pour HIER
        DailyWeather hier = data.getHier();
        if (hier != null) {
            textViewDateHier.setText("Date: " + hier.getDate());
            textViewMatinHier.setText(String.format("Matin: %.1f°C", hier.getMatin()));
            textViewMidiHier.setText(String.format("Midi: %.1f°C", hier.getMidi()));
            textViewSoirHier.setText(String.format("Soir: %.1f°C", hier.getSoir()));
            textViewDescriptionHier.setText("Description: " + hier.getDescription());
        }

        // Afficher les données pour AUJOURD'HUI
        DailyWeather aujourdHui = data.getAujourdHui();
        if (aujourdHui != null) {
            textViewDateAujourdhui.setText("Date: " + aujourdHui.getDate());
            textViewMatinAujourdhui.setText(String.format("Matin: %.1f°C", aujourdHui.getMatin()));
            textViewMidiAujourdhui.setText(String.format("Midi: %.1f°C", aujourdHui.getMidi()));
            textViewSoirAujourdhui.setText(String.format("Soir: %.1f°C", aujourdHui.getSoir()));
            textViewDescriptionAujourdhui.setText("Description: " + aujourdHui.getDescription());
        }

        // Afficher les données pour DEMAIN
        DailyWeather demain = data.getDemain();
        if (demain != null) {
            textViewDateDemain.setText("Date: " + demain.getDate());
            textViewMatinDemain.setText(String.format("Matin: %.1f°C", demain.getMatin()));
            textViewMidiDemain.setText(String.format("Midi: %.1f°C", demain.getMidi()));
            textViewSoirDemain.setText(String.format("Soir: %.1f°C", demain.getSoir()));
            textViewDescriptionDemain.setText("Description: " + demain.getDescription());
        }
    }
}