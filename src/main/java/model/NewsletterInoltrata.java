package model;

import java.sql.Timestamp;

public class NewsletterInoltrata
{
    private int ID;
    private String titolo;
    private String img;
    private String descrizione;
    private Timestamp data_Registrazione;

    public NewsletterInoltrata(int ID, String titolo, String img, String descrizione, Timestamp data_Registrazione) {
        this.ID = ID;
        this.titolo = titolo;
        this.img = img;
        this.descrizione = descrizione;
        this.data_Registrazione = data_Registrazione;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Timestamp getData_Registrazione() {
        return data_Registrazione;
    }

    public void setData_Registrazione(Timestamp data_Registrazione) {
        this.data_Registrazione = data_Registrazione;
    }
}
