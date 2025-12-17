package sn.ucao.meteoapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RegionsAdapter extends RecyclerView.Adapter<RegionsAdapter.RegionViewHolder> {

    private List<String> regionsList; // Liste des noms de régions (String)
    private OnRegionClickListener listener; // Écouteur pour les clics

    // Interface pour gérer les clics sur les éléments de la liste
    public interface OnRegionClickListener {
        void onRegionClick(String regionName);
    }

    // Constructeur de l'adaptateur
    public RegionsAdapter(List<String> regionsList, OnRegionClickListener listener) {
        this.regionsList = regionsList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RegionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Cette méthode est appelée quand le RecyclerView a besoin d'une nouvelle vue pour un élément.
        // On "gonfle" (inflate) le layout de l'élément de liste (item_region.xml).
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_region, parent, false);
        return new RegionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RegionViewHolder holder, int position) {
        // Cette méthode est appelée pour lier les données à une vue existante.
        String regionName = regionsList.get(position); // Récupère le nom de la région pour la position actuelle
        holder.textViewRegionName.setText(regionName); // Met à jour le TextView avec le nom de la région

        // Gère le clic sur l'élément de la liste
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRegionClick(regionName); // Appelle la méthode onRegionClick de l'écouteur
            }
        });
    }

    @Override
    public int getItemCount() {
        // Retourne le nombre total d'éléments dans la liste
        return regionsList.size();
    }

    // --- Classe interne ViewHolder ---
    // Le ViewHolder contient les références aux vues de chaque élément de la liste.
    public static class RegionViewHolder extends RecyclerView.ViewHolder {
        TextView textViewRegionName;
        ImageView imageViewLocationIcon;
        ImageView imageViewArrow;
        public RegionViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewRegionName = itemView.findViewById(R.id.textViewRegionName);
            imageViewLocationIcon = itemView.findViewById(R.id.imageViewLocationIcon);
            imageViewArrow = itemView.findViewById(R.id.imageViewArrow);
        }
    }
}