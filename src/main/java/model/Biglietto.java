package model;

import java.sql.Timestamp;

public class Biglietto
{
    private int ID;
    private double tariffa;
    private String tipo;
    private String note;
    private Timestamp data_Registrazione;

    public Biglietto(int ID, double tariffa, String tipo, String note, Timestamp data_Registrazione)
    {
        this.ID = ID;
        this.tariffa = tariffa;
        this.tipo = tipo;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public double getTariffa() {
        return tariffa;
    }

    public void setTariffa(double tariffa) {
        this.tariffa = tariffa;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
}
