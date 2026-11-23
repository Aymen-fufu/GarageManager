package model;

public class Vehicule {

    private Integer id;
    private String immatriculation;
    private String modele;
    private String marque;
    private Integer kilometrage;

    public Vehicule(){

    }

    public Integer getId(){
        return id;
    }
    public String getImmatriculation(){
        return immatriculation;
    }
    public String getModele(){
        return modele;
    }
    public String getMarque(){
        return marque;
    }
    public Integer getKilometrage() {return kilometrage;}

    public void setId(Integer nvId){
        this.id = nvId;
    }
    public void setImmatriculation(String nvImmatriculation){
        this.immatriculation = nvImmatriculation;
    }
    public void setModele(String nvModele){
        this.modele = nvModele;
    }
    public void setMarque(String nvMarque){
        this.marque = nvMarque;
    }
    public void setKilometrage(Integer nvKilometrage){
        this.kilometrage = nvKilometrage;
    }
}
