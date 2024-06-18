package model;

import java.sql.Timestamp;

public class Carrello
{
    private int ID;
    private double costo_Totale;
    private String note;
    private Timestamp data_Registrazione;
    private Timestamp data_Ultimo_Accesso;
    private int IDutente;
    private String nome_Utente;
    private String cognome_Utente;
    private String username;

    public Carrello()
    {

    }

    public Carrello(int ID, double costo_Totale, String note, Timestamp data_Registrazione, Timestamp data_Ultimo_Accesso, int IDutente, String nome_Utente, String cognome_Utente, String username)
    {
        this.ID = ID;
        this.costo_Totale = costo_Totale;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
        this.data_Ultimo_Accesso = data_Ultimo_Accesso;
        this.IDutente = IDutente;
        this.nome_Utente = nome_Utente;
        this.cognome_Utente = cognome_Utente;
        this.username = username;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public double getCosto_Totale() {
        return costo_Totale;
    }

    public void setCosto_Totale(double costo_Totale) {
        this.costo_Totale = costo_Totale;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Timestamp getData_Registrazione() {
        return data_Registrazione;
    }

    public void setData_Registrazione(Timestamp data_Registrazione) {
        this.data_Registrazione = data_Registrazione;
    }

    public Timestamp getData_Ultimo_Accesso() {
        return data_Ultimo_Accesso;
    }

    public void setData_Ultimo_Accesso(Timestamp data_Ultimo_Accesso) {
        this.data_Ultimo_Accesso = data_Ultimo_Accesso;
    }

    public int getIDutente() {
        return IDutente;
    }

    public void setIDutente(int IDutente) {
        this.IDutente = IDutente;
    }

    public String getNome_Utente() {
        return nome_Utente;
    }

    public void setNome_Utente(String nome_Utente) {
        this.nome_Utente = nome_Utente;
    }

    public String getCognome_Utente() {
        return cognome_Utente;
    }

    public void setCognome_Utente(String cognome_Utente) {
        this.cognome_Utente = cognome_Utente;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
