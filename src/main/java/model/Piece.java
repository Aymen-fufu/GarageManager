package model;

public class Piece {

    private Integer id;
    private String designation;
    private Integer prix;
    private Integer quantiteStock;
    private String reference;
    private Integer seuilAlerte;

    public Piece (String designation, Integer prix){
        this.designation = designation;
        this.prix = prix;
    }

    public String getDesignation (){
        return designation;
    }

    public Integer getPrix() {
        return prix;
    }
}
