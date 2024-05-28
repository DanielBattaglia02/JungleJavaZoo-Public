package model;

import java.sql.Timestamp;

public class Admin
{
    private int ID;
    private String username;
    private Timestamp data_Registrazione;
    private Timestamp data_Ultimo_Accesso;

    public Admin(int ID, String username, Timestamp data_Registrazione, Timestamp data_Ultimo_Accesso)
    {
        this.ID = ID;
        this.username = username;
        this.data_Registrazione = data_Registrazione;
        this.data_Ultimo_Accesso = data_Ultimo_Accesso;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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
