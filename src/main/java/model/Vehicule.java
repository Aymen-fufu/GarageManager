package model;

public class Vehicule {

    private Integer id;
    private String immatriculation;
    private String modele;
    private String marque;
    private Integer kilometrage;

    public Vehicule(String immatriculation, String modele){
        this.immatriculation = immatriculation;
        this.modele = modele;
    }

    public String getImmatriculation(){
        return immatriculation;
    }

    public String getModele(){
        return modele;
    }
}
