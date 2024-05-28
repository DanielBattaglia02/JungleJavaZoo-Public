package model;

import java.sql.Timestamp;

public class BarRistorante
{
    private int ID;
    private String stato;
    private String nome;
    private String descrizione;
    private int numTavoli;
    private String note;
    private Timestamp dataRegistrazione;
    private int IDarea;
    private String nomeArea;

    public BarRistorante(int ID, String stato, String nome, String descrizione, int numTavoli, String note, Timestamp dataRegistrazione, int IDarea, String nomeArea)
    {
        this.ID = ID;
        this.stato = stato;
        this.nome = nome;
        this.descrizione = descrizione;
        this.numTavoli = numTavoli;
        this.note = note;
        this.dataRegistrazione = dataRegistrazione;
        this.IDarea = IDarea;
        this.nomeArea = nomeArea;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public int getNumTavoli() {
        return numTavoli;
    }

    public void setNumTavoli(int numTavoli) {
        this.numTavoli = numTavoli;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Timestamp getDataRegistrazione() {
        return dataRegistrazione;
    }

    public void setDataRegistrazione(Timestamp dataRegistrazione) {
        this.dataRegistrazione = dataRegistrazione;
    }

    public int getIDarea() {
        return IDarea;
    }

    public void setIDarea(int IDarea) {
        this.IDarea = IDarea;
    }

    public String getNomeArea() {
        return nomeArea;
    }

    public void setNomeArea(String nomeArea) {
        this.nomeArea = nomeArea;
    }
}
