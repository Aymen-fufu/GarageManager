package model;

import java.sql.Date;

public class Intervention {

    private Integer id;
    private Date dateEntree;
    private Date dateSortie;
    private String descriptionPanne;
    private String diagnostic;
    private Boolean statut;

    public Intervention (){

    }

    public Integer getId (){
        return id;
    }
    public Date getDateEntree() {

        return dateEntree;
    }
    public Date getDateSortie(){
        return dateSortie;
    }
    public String getDescriptionPanne(){
        return descriptionPanne;
    }
    public String getDiagnostic(){
        return diagnostic;
    }
    public Boolean getStatut(){
        return statut;
    }

    public void setId(Integer nvId){
        this.id = nvId;
    }
    public void setDateEntree(Date nvDateEntree){
        this.dateEntree = nvDateEntree;
    }
    public void setDateSortie(Date nvDateSortie){
        this.dateSortie = nvDateSortie;
    }
    public void setDescriptionPanne(String nvDescriptionPanne){
        this.descriptionPanne = nvDescriptionPanne;
    }
    public void setDiagnostic(String nvDiagnostic){
        this.diagnostic = nvDiagnostic;
    }
    public void setStatut(Boolean nvStatut){
        this.statut = nvStatut;
    }

}
