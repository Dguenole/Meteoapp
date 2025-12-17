package sn.ucao.meteoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent; // Ajoutez cette importation
import android.os.Bundle;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements RegionsAdapter.OnRegionClickListener {

    private RecyclerView recyclerViewRegions;
    private RegionsAdapter regionsAdapter;
    private List<String> regionsList; // Pour stocker les noms des régions
    private ApiService apiService; // Instance de notre interface API

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Lie l'activité à son layout XML

        recyclerViewRegions = findViewById(R.id.recyclerViewRegions);
        recyclerViewRegions.setLayoutManager(new LinearLayoutManager(this));

        regionsList = new ArrayList<>(); // Initialisation de la liste vide
        regionsAdapter = new RegionsAdapter(regionsList, this); // 'this' car MainActivity implémente l'écouteur
        recyclerViewRegions.setAdapter(regionsAdapter);

        // Initialiser l'ApiService en utilisant notre ApiClient
        apiService = ApiClient.getApiService();

        // Appeler la méthode pour charger les régions
        loadRegions();
    }

    private void loadRegions() {
        // Faire l'appel API pour obtenir la liste des régions
        apiService.getRegions().enqueue(new Callback<RegionsResponse>() {
            @Override
            public void onResponse(Call<RegionsResponse> call, Response<RegionsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    RegionsResponse regionsResponse = response.body();
                    if (regionsResponse.isSuccess() && regionsResponse.getRegions() != null) {
                        // Si la requête a réussi et qu'il y a des données
                        regionsList.clear(); // Effacer les données précédentes
                        regionsList.addAll(regionsResponse.getRegions()); // Ajouter les nouvelles régions
                        regionsAdapter.notifyDataSetChanged(); // Notifier l'adaptateur que les données ont changé
                        Toast.makeText(MainActivity.this, regionsResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    } else {
                        // Gérer le cas où success est false ou regions est null (erreur de l'API)
                        Toast.makeText(MainActivity.this, "Erreur API: " + regionsResponse.getMessage(), Toast.LENGTH_LONG).show();
                    }
                } else {
                    // Gérer les réponses non réussies (ex: 404, 500)
                    Toast.makeText(MainActivity.this, "Erreur de chargement des régions: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<RegionsResponse> call, Throwable t) {
                // Gérer les erreurs réseau
                Toast.makeText(MainActivity.this, "Erreur réseau: " + t.getMessage(), Toast.LENGTH_LONG).show();
                t.printStackTrace(); // Pour le débogage, imprimez la trace de la pile
            }
        });
    }

    @Override
    public void onRegionClick(String regionName) {
        // Créer un Intent pour lancer WeatherDetailsActivity
        Intent intent = new Intent(MainActivity.this, WeatherDetailsActivity.class);
        // Ajouter le nom de la région à l'Intent pour le passer à la nouvelle activité
        intent.putExtra(WeatherDetailsActivity.EXTRA_REGION_NAME, regionName);
        // Lancer l'activité
        startActivity(intent);
    }
}