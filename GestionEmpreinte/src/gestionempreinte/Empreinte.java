/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionempreinte;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="empreinte")
public class Empreinte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="Id")
    private int Id;

    @Column(name="Livre")
    private String Livre;

    @Column(name="Empreinteur")
    private String Empreinteur;

    @Column(name="DateEmpreinte")
    private Date DateEmpreinte;

    @Column(name="DateRetour")
    private Date DateRetour;

    public Empreinte() {}

    public Empreinte(String Livre, String Empreinteur, Date DateEmpreinte, Date DateRetour) {
        this.Livre = Livre;
        this.Empreinteur = Empreinteur;
        this.DateEmpreinte = DateEmpreinte;
        this.DateRetour = DateRetour;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getLivre() {
        return Livre;
    }

    public void setLivre(String Livre) {
        this.Livre = Livre;
    }

    public String getEmpreinteur() {
        return Empreinteur;
    }

    public void setEmpreinteur(String Empreinteur) {
        this.Empreinteur = Empreinteur;
    }

    public Date getDateEmpreinte() {
        return DateEmpreinte;
    }

    public void setDateEmpreinte(Date DateEmpreinte) {
        this.DateEmpreinte = DateEmpreinte;
    }

    public Date getDateRetour() {
        return DateRetour;
    }

    public void setDateRetour(Date DateRetour) {
        this.DateRetour = DateRetour;
    }
}
