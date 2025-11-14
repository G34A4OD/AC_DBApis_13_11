package com.example.ac_dbapis_13_11.model;

import com.google.gson.annotations.SerializedName;

public class Character {

    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("ki")
    private String ki;

    @SerializedName("max_ki")
    private String maxKi;

    @SerializedName("race")
    private String race;

    @SerializedName("gender")
    private String gender;

    @SerializedName("description")
    private String description;

    @SerializedName("image")
    private String image;

    // 👉 Constructor vacío (lo necesita SQLite y Retrofit)
    public Character() { }

    // 👉 (Opcional) constructor con parámetros
    public Character(int id, String name, String image, String race) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.race = race;
    }

    // ===== GETTERS =====
    public int getId() { return id; }
    public String getName() { return name; }
    public String getKi() { return ki; }
    public String getMaxKi() { return maxKi; }
    public String getRace() { return race; }
    public String getGender() { return gender; }
    public String getDescription() { return description; }
    public String getImage() { return image; }

    // ===== SETTERS =====
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setKi(String ki) { this.ki = ki; }
    public void setMaxKi(String maxKi) { this.maxKi = maxKi; }
    public void setRace(String race) { this.race = race; }
    public void setGender(String gender) { this.gender = gender; }
    public void setDescription(String description) { this.description = description; }
    public void setImage(String image) { this.image = image; }
}