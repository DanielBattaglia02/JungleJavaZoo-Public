package model;

import java.sql.Time;
import java.sql.Timestamp;

public class Habitat
{
    private int ID;
    private String img;
    private String nome;
    private String descrizione;
    private int numMaxAnimali;
    private String note;
    private Timestamp data_Registrazione;
    private int IDarea;
    private String nomeArea;
    private int IDspecie;
    private String nomeSpecie;
    private int num_Animali;

    public Habitat(int ID, String img, String nome, String descrizione, int numMaxAnimali, String note, Timestamp data_Registrazione, int IDarea, String nomeArea, int IDspecie, String nomeSpecie, int num_Animali) {
        this.ID = ID;
        this.img = img;
        this.nome = nome;
        this.descrizione = descrizione;
        this.numMaxAnimali = numMaxAnimali;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
        this.IDarea = IDarea;
        this.nomeArea = nomeArea;
        this.IDspecie = IDspecie;
        this.nomeSpecie = nomeSpecie;
        this.num_Animali = num_Animali;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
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

    public int getNumMaxAnimali() {
        return numMaxAnimali;
    }

    public void setNumMaxAnimali(int numMaxAnimali) {
        this.numMaxAnimali = numMaxAnimali;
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

    public int getIDspecie() {
        return IDspecie;
    }

    public void setIDspecie(int IDspecie) {
        this.IDspecie = IDspecie;
    }

    public String getNomeSpecie() {
        return nomeSpecie;
    }

    public void setNomeSpecie(String nomeSpecie) {
        this.nomeSpecie = nomeSpecie;
    }

    public int getNum_Animali() {
        return num_Animali;
    }

    public void setNum_Animali(int num_Animali) {
        this.num_Animali = num_Animali;
    }
}
