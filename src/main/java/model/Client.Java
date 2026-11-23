package model;

import com.sun.org.apache.xml.internal.dtm.ref.DTMDefaultBaseIterators;

public class Client {

    private Integer id;
    private String nom;
    private String prenom;
    private Integer telephone;
    private String email;
    private Boolean actif;

    public Client(){

    }

    public Integer getId(){return id;}
    public String getNom(){
        return nom;
    }
    public String getPrenom(){
        return prenom;
    }
    public String getEmail() {return email;}
    public Integer getTelephone(){return telephone;}
    public Boolean getActif(){return actif;}

    public void setId(Integer nvId){
        this.id = nvId;
    }
    public void setNom(String nvNom){
        this.nom = nvNom;
    }
    public void setPrenom(String nvPrenom){
        this.prenom = nvPrenom;
    }
    public void setTelephone(Integer nvTelephone){
        this.telephone = nvTelephone;
    }
    public void setEmail (String nvEmail){
        this.email = nvEmail;
    }
    public void setActif(Boolean nvActif){
        this.actif = nvActif;
    }


}
