package model;

public class Piece {

    private Integer id;
    private String designation;
    private Integer prix;
    private Integer quantiteStock;
    private String reference;
    private Integer seuilAlerte;

    public Piece (){
    }

    public Integer getId(){
        return id;
    }
    public String getDesignation (){
        return designation;
    }
    public Integer getPrix() {
        return prix;
    }
    public Integer getQuantiteStock(){
        return quantiteStock;
    }
    public String getReference(){
        return reference;
    }
    public Integer getSeuilAlerte(){
        return seuilAlerte;
    }

    public void setId(Integer nvId){
        this.id = nvId;
    }
    public void setDesignation(String nvDesignation){
        this.designation = nvDesignation;
    }
    public void setPrix(Integer nvPrix){
        this.prix = nvPrix;
    }
    public void setQuantiteStock (Integer nvQuantiteStock){
        this.quantiteStock = nvQuantiteStock;
    }
    public void setReference (String nvReference){
        this.reference = nvReference;
    }
    public void setSeuilAlerte(Integer nvSeuilAlerte){
        this.seuilAlerte = nvSeuilAlerte;
    }
}
