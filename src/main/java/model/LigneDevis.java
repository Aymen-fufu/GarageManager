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

    public Integer getId(){
        return id;
    }
    public String getDesignation (){
        return designation;
    }
    public Integer getQuantite (){
        return quantite;
    }
    public Integer getPrixUnitaire(){
        return prixUnitaire;
    }
    public String getTypeLigne(){
        return typeLigne;
    }

    public void setId(Integer nvId){
        this.id = nvId;
    }
    public void setDesignation(String nvDesignation){
        this.designation = nvDesignation;
    }
    public void setQuantite(Integer nvQuantite){
        this.quantite = nvQuantite;
    }
    public void setPrixUnitaire(Integer nvPrixUnitaire){
        this.prixUnitaire = nvPrixUnitaire;
    }
    public void setTypeLigne(String nvTypeLigne){
        this.typeLigne = nvTypeLigne;
    }


}
