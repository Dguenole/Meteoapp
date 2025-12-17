package sn.ucao.meteoapp;

public class Region {
    private String name;
    private String apiId;

    public Region(String name, String apiId) {
        this.name = name;
        this.apiId = apiId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getApiId() {
        return apiId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setApiId(String apiId) {
        this.apiId = apiId;
    }
}