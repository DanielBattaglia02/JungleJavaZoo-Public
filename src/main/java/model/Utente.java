package model;

import java.sql.Date;
import java.sql.Timestamp;

public class Utente
{
    private int ID;
    private String nome;
    private String cognome;
    private String sesso;
    private String email;
    private String username;
    private Date data_Di_Nascita;
    private int IDcarrello;
    private Timestamp data_Registrazione;
    private Timestamp data_Ultimo_Accesso;

    public Utente(int ID, String nome, String cognome, String sesso, String email, String username, Date data_Di_Nascita, int IDcarrello, Timestamp data_Registrazione, Timestamp data_Ultimo_Accesso)
    {
        this.ID = ID;
        this.nome = nome;
        this.cognome = cognome;
        this.sesso = sesso;
        this.email = email;
        this.username = username;
        this.data_Di_Nascita = data_Di_Nascita;
        this.IDcarrello = IDcarrello;
        this.data_Registrazione = data_Registrazione;
        this.data_Ultimo_Accesso = data_Ultimo_Accesso;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getSesso() {
        return sesso;
    }

    public void setSesso(String sesso) {
        this.sesso = sesso;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Date getData_Di_Nascita() {
        return data_Di_Nascita;
    }

    public void setData_Di_Nascita(Date data_Di_Nascita) {
        this.data_Di_Nascita = data_Di_Nascita;
    }

    public int getIDcarrello() {
        return IDcarrello;
    }

    public void setIDcarrello(int IDcarrello) {
        this.IDcarrello = IDcarrello;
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
}
