package sn.ucao.meteoapp;


import java.util.List;
import com.google.gson.annotations.SerializedName;

public class RegionsResponse {
    @SerializedName("success")
    private boolean success;
    @SerializedName("regions")
    private List<String> regions;
    @SerializedName("total")
    private int total;
    @SerializedName("message")
    private String message;

    // Getters
    public boolean isSuccess() {
        return success;
    }

    public List<String> getRegions() {
        return regions;
    }

    public int getTotal() {
        return total;
    }

    public String getMessage() {
        return message;
    }

    // Setters (optionnels, mais souvent utiles pour la flexibilité)
    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setRegions(List<String> regions) {
        this.regions = regions;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}