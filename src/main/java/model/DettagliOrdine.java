package model;

import java.sql.Timestamp;

public class DettagliOrdine
{
    private int ID;
    private double costo;
    private int quantita;
    private Timestamp data_Registrazione;
    private int IDordine;
    private int IDbiglietto;
    private String tipo_Biglietto;

    public DettagliOrdine(int ID, double costo, int quantita, Timestamp data_Registrazione, int IDordine, int IDbiglietto, String tipo_Biglietto)
    {
        this.ID = ID;
        this.costo = costo;
        this.quantita = quantita;
        this.data_Registrazione = data_Registrazione;
        this.IDordine = IDordine;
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

    public int getIDordine() {
        return IDordine;
    }

    public void setIDordine(int IDordine) {
        this.IDordine = IDordine;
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
