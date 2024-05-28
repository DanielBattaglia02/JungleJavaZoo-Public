package model;

import java.sql.Timestamp;

public class Area
{
    private int ID;
    private String nome;
    private String note;
    private Timestamp data_Registrazione;

    public Area(int id, String nome, String note, Timestamp data_Registrazione)
    {
        this.ID = id;
        this.nome = nome;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
    }

    public int getID() {
        return ID;
    }

    public void setId(int id) {
        this.ID = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
