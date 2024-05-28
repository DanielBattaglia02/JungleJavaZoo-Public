package model;

import java.sql.Timestamp;

public class Animale
{
    private int ID;
    private String nome;
    private String specie;
    private String note;
    private Timestamp data_Registrazione;
    private int IDhabitat;
    private String nomeHabitat;
    private int IDspecie;
    private String nomeSpecie;
    private int IDtipologia_Habitat;
    private String nomeTipologiaHabitat;

    public Animale(int ID, String nome, String note, Timestamp data_Registrazione, int IDhabitat, String nomeHabitat, int IDspecie, String nomeSpecie, int IDtipologia_Habitat, String nomeTipologiaHabitat)
    {
        this.ID = ID;
        this.nome = nome;
        this.note = note;
        this.data_Registrazione = data_Registrazione;
        this.IDhabitat = IDhabitat;
        this.nomeHabitat = nomeHabitat;
        this.IDspecie = IDspecie;
        this.nomeSpecie = nomeSpecie;
        this.IDtipologia_Habitat = IDtipologia_Habitat;
        this.nomeTipologiaHabitat = nomeTipologiaHabitat;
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

    public int getIDhabitat() {
        return IDhabitat;
    }

    public void setIDhabitat(int IDhabitat) {
        this.IDhabitat = IDhabitat;
    }

    public String getNomeHabitat() {
        return nomeHabitat;
    }

    public void setNomeHabitat(String nomeHabitat) {
        this.nomeHabitat = nomeHabitat;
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

    public int getIDtipologia_Habitat() {
        return IDtipologia_Habitat;
    }

    public void setIDtipologia_Habitat(int IDtipologia_Habitat) {
        this.IDtipologia_Habitat = IDtipologia_Habitat;
    }

    public String getNomeTipologiaHabitat() {
        return nomeTipologiaHabitat;
    }

    public void setNomeTipologiaHabitat(String nomeTipologiaHabitat) {
        this.nomeTipologiaHabitat = nomeTipologiaHabitat;
    }
}
