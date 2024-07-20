package model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class DettagliCarrello
{
    private int ID;
    private double costo;
    private int quantita;
    private Timestamp data_Registrazione;
    private Timestamp data_Ultima_Modifica;
    private int IDcarrello;
    private int IDbiglietto;
    private String tipo_Biglietto;

    public DettagliCarrello(int ID, double costo, int quantita, Timestamp data_Registrazione, Timestamp data_Ultima_Modifica, int IDcarrello, int IDbiglietto, String tipo_Biglietto)
    {
        this.ID = ID;
        this.costo = costo;
        this.quantita = quantita;
        this.data_Registrazione = data_Registrazione;
        this.data_Ultima_Modifica = data_Ultima_Modifica;
        this.IDcarrello = IDcarrello;
        this.IDbiglietto = IDbiglietto;
        this.tipo_Biglietto = tipo_Biglietto;
    }

    public DettagliCarrello(double costo, int quantita, int IDbiglietto, String tipo_Biglietto)
    {
        this.ID = 0;
        this.costo = costo;
        this.quantita = quantita;

        LocalDateTime now = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(now);
        this.data_Registrazione = timestamp;
        this.data_Ultima_Modifica = timestamp;

        this.IDcarrello = 0;
        this.IDbiglietto = IDbiglietto;
        this.tipo_Biglietto = tipo_Biglietto;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public Timestamp getData_Registrazione() {
        return data_Registrazione;
    }

    public void setData_Registrazione(Timestamp data_Registrazione) {
        this.data_Registrazione = data_Registrazione;
    }

    public Timestamp getData_Ultima_Modifica() {
        return data_Ultima_Modifica;
    }

    public void setData_Ultima_Modifica(Timestamp data_Ultima_Modifica) {
        this.data_Ultima_Modifica = data_Ultima_Modifica;
    }

    public int getIDcarrello() {
        return IDcarrello;
    }

    public void setIDcarrello(int IDcarrello) {
        this.IDcarrello = IDcarrello;
    }

    public int getIDbiglietto() {
        return IDbiglietto;
    }

    public void setIDbiglietto(int IDbiglietto) {
        this.IDbiglietto = IDbiglietto;
    }

    public String getTipo_Biglietto() {
        return tipo_Biglietto;
    }

    public void setTipo_Biglietto(String tipo_Biglietto) {
        this.tipo_Biglietto = tipo_Biglietto;
    }
}

