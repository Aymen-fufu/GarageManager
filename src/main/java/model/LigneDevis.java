package model;

public class LigneDevis {

    private Integer id;
    private String designation;
    private Integer quantite;
    private Integer prixUnitaire;
    private String typeLigne;

    public LigneDevis (String designation, Integer quantite){
        this.designation = designation;
        this.quantite = quantite;
    }

    public String getDesignation (){
        return designation;
    }

    public Integer getQuantite (){

        return quantite;
    }
}
