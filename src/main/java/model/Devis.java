package model;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.Date;

public class Devis {

    private Integer id;
    private Date dateCreation;
    private Boolean statut;

    public Devis(Date dateCreation, Boolean statut){
        this.dateCreation = dateCreation;
        this.statut = statut;
    }

    public Date getDateCreation(){
        return dateCreation;
    }

    public Boolean getStatut(){
        return statut;
    }
}
