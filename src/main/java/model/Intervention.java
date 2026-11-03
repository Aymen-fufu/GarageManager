package model;

import java.util.Date;

public class Intervention {

    private Integer id;
    private Date dateEntree;
    private Date dateSortie;
    private String descriptionPanne;
    private String diagnostic;
    private Boolean statut;

    public Intervention (Date dateEntree, Date dateSortie){

        this.dateEntree = dateEntree;
        this.dateSortie = dateSortie;
    }

    public Date getDateEntree() {
        return dateEntree;
    }

    public Date getDateSortie(){
        return dateSortie;
    }
}
