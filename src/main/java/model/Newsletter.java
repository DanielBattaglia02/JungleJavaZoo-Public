package model;

import java.sql.Timestamp;

public class Newsletter
{
    private int ID;
    private String email;
    private Timestamp data_Registrazione;

    public Newsletter()
    {

    }

    public Newsletter(int ID, String email, Timestamp data_Registrazione)
    {
        this.ID = ID;
        this.email = email;
        this.data_Registrazione = data_Registrazione;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Timestamp getData_Registrazione() {
        return data_Registrazione;
    }

    public void setData_Registrazione(Timestamp data_Registrazione) {
        this.data_Registrazione = data_Registrazione;
    }
}
