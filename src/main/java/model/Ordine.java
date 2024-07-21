package model;

import java.sql.Timestamp;

public class Ordine
{
    private int ID;
    private String codice;
    private double costo_Totale;
    private String note;
    private Timestamp data_Registrazione;
    private int IDutente;
    private String nome_Utente;
    private String cognome_Utente;
    private String username;
    private int IDcarrello;
    private String usabile;

    public Ordine(int ID, String codice, double costo_Totale, String note, Timestamp data_Registrazione, int IDutente, String nome_Utente, String cognome_Utente, String username, int IDcarrello) {
        this.ID = ID;
        this.codice = codice;
        this.costo_Totale = costo_Totale;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
        this.IDutente = IDutente;
        this.nome_Utente = nome_Utente;
        this.cognome_Utente = cognome_Utente;
        this.username = username;
        this.IDcarrello = IDcarrello;
        this.usabile = "utilizzabile";
    }

    public Ordine(int ID, String codice, double costo_Totale, String note, Timestamp data_Registrazione, int IDutente, String nome_Utente, String cognome_Utente, String username, int IDcarrello, String usabile) {
        this.ID = ID;
        this.codice = codice;
        this.costo_Totale = costo_Totale;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
        this.IDutente = IDutente;
        this.nome_Utente = nome_Utente;
        this.cognome_Utente = cognome_Utente;
        this.username = username;
        this.IDcarrello = IDcarrello;
        this.usabile = usabile;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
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

    public int getIDcarrello() {
        return IDcarrello;
    }

    public void setIDcarrello(int IDcarrello) {
        this.IDcarrello = IDcarrello;
    }

    public String getUsabile() {
        return usabile;
    }

    public void setUsabile(String usabile) {
        this.usabile = usabile;
    }
}