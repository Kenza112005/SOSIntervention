package com.example.sosintervention;

// Hadhi classe Expert: kol objet menha ywakkel 3la khaddem wa7ed
public class Expert {

    // les attributs kima talbhom l'enonce
    private String nom;
    private String specialite;
    private double tarifHoraire; // b dinar (DT)
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible; // true ken fadhi, false ken le
    private int iconeResId; // l'id mta3 taswira fi drawable

    // constructeur: bih nasn3ou expert jdid w n3abbiw m3loumatou
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // les getters: bihom na9raw el valeurs men barra el classe
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}