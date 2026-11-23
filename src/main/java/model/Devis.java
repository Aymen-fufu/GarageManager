package model;

import java.sql.Date;

public class Devis {

    private Integer id;
    private Date dateCreation;
    private Boolean statut;

    public Devis(){
    }

    public Integer getId(){
        return id;
    }
    public Date getDateCreation(){
        return dateCreation;
    }
    public Boolean getStatut(){
        return statut;
    }

    public void setId(Integer nvId){
        this.id = nvId;
    }
    public void setDateCreation(Date nvDateCreation){
        this.dateCreation = nvDateCreation;
    }
    public void setStatut (Boolean nvStatut){
        this.statut = nvStatut;
    }
}
