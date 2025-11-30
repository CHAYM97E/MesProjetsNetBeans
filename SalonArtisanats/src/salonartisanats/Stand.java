package salonartisanats;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="stands")
public class Stand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    @Column(name="Client")
    private String client;
    @Column(name="categorie")
    private String category;
    @Column(name="prix")
    private int prix;

    public Stand() {
    }

    public Stand(String client, String category, int prix) {
        this.client = client;
        this.category = category;
        this.prix = prix;
    }

    public int getId() {
        return id;
    }

    public String getClient() {
        return client;
    }

    public String getCategory() {
        return category;
    }

    public int getPrix() {
        return prix;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }
    
    
}
