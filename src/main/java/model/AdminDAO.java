package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO
{
    private Connessione connessione;

    public AdminDAO() {
        connessione = new Connessione();
    }

    public List<Admin> visualizzaTutto()
    {
        List<Admin> admins = new ArrayList<>();

        String query = "SELECT * FROM admin";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String username = resultSet.getString("username");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                Timestamp dataUltimoAccesso = resultSet.getTimestamp("data_Ultimo_Accesso");

                Admin admin = new Admin(ID, username, dataRegistrazione, dataUltimoAccesso);
                admins.add(admin);
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
        finally
        {
            if (connessione != null)
            {
                try
                {
                    connessione.closeConnection();
                }
                catch (SQLException e)
                {
                    throw new RuntimeException(e);
                }
            }
        }

        return admins;
    }
}
