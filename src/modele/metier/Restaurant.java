/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.metier;

/**
 *
 * @author yanou
 */
public class Restaurant {
    private int idR;
    private String nom;
    private int numAdrR;
    private String voieAdrR;
    private int cpR;
    private String villeR;
    private float lat;
    private float longi;
    private String descr;
    private String horaire;

    public Restaurant(int idR, String nom, int numAdrR, String voieAdrR, int cpR, String villeR, float lat, float longi, String descr, String horaire) {
        this.idR = idR;
        this.nom = nom;
        this.numAdrR = numAdrR;
        this.voieAdrR = voieAdrR;
        this.cpR = cpR;
        this.villeR = villeR;
        this.lat = lat;
        this.longi = longi;
        this.descr = descr;
        this.horaire = horaire;
    }

    public int getIdR() {
        return idR;
    }

    public void setIdR(int idR) {
        this.idR = idR;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNumAdrR() {
        return numAdrR;
    }

    public void setNumAdrR(int numAdrR) {
        this.numAdrR = numAdrR;
    }

    public String getVoieAdrR() {
        return voieAdrR;
    }

    public void setVoieAdrR(String voieAdrR) {
        this.voieAdrR = voieAdrR;
    }

    public int getCpR() {
        return cpR;
    }

    public void setCpR(int cpR) {
        this.cpR = cpR;
    }

    public String getVilleR() {
        return villeR;
    }

    public void setVilleR(String villeR) {
        this.villeR = villeR;
    }

    public float getLat() {
        return lat;
    }

    public void setLat(float lat) {
        this.lat = lat;
    }

    public float getLongi() {
        return longi;
    }

    public void setLongi(float longi) {
        this.longi = longi;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public String getHoraire() {
        return horaire;
    }

    public void setHoraire(String horaire) {
        this.horaire = horaire;
    }
}
