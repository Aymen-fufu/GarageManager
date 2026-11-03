package model;

public class Client {

    private Integer id;
    private String nom;
    private String prenom;
    private Integer telephone;
    private String email;
    private Boolean actif;

    public Client(String nom, String prenom){
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getNom(){
        return nom;
    }

    public String getPrenom(){
        return prenom;
    }
}
