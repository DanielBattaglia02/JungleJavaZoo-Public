package model;

import java.sql.Timestamp;

public class TipologiaHabitat
{
    private int ID;
    private String nome;
    private Timestamp data_Registrazione;

    public TipologiaHabitat(int ID, String nome, Timestamp data_Registrazione)
    {
        this.ID = ID;
        this.nome = nome;
        this.data_Registrazione = data_Registrazione;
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

    public Timestamp getData_Registrazione() {
        return data_Registrazione;
    }

    public void setData_Registrazione(Timestamp data_Registrazione) {
        this.data_Registrazione = data_Registrazione;
    }
}
