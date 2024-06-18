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

        String query = "SELECT * FROM admin ORDER BY data_Ultimo_Accesso DESC";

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

    public void modificaDataUltimoAccesso(int ID)
    {
        String query = "UPDATE admin SET data_Ultimo_Accesso = CURRENT_TIMESTAMP() WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, ID);
            statement.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    public String modificaUsername(String username, int IDa)
    {
        String result = null;

        String query = "SELECT * FROM admin WHERE username = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();

            if (!resultSet.next())
            {
                String query2 = "UPDATE admin SET username = ? WHERE ID = ?";

                PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
                statement2.setString(1, username);
                statement2.setInt(2, IDa);
                int rowsAffected2 = statement2.executeUpdate();

                if (rowsAffected2 > 0)
                {
                    result = "1";   //aggiornamento avvenuto
                }
                else
                {
                    result = "2";   //problemi nell'aggiornamento
                }
            }
            else
            {
                result = "0";   //username già presente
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

        return result;
    }

    public Admin elencoInformazioni(int IDa)
    {
        Admin admin = null;

        String query = "SELECT ID, username, data_Registrazione, data_Ultimo_Accesso FROM admin WHERE ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDa);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String username = resultSet.getString("username");
                Timestamp dataRegistrazione= resultSet.getTimestamp("data_Registrazione");
                Timestamp dataUltimoAccesso = resultSet.getTimestamp("data_Ultimo_Accesso");

                admin = new Admin(ID, username, dataRegistrazione, dataUltimoAccesso);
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

        return admin;
    }

    public String restituisciPassword(int IDa)
    {
        String result = null;

        String query = "SELECT password FROM admin WHERE ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDa);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                result = resultSet.getString("password");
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

        return result;
    }

    public String modificaPassword(String pass, int ID)
    {
        String result = null;

        String query = "UPDATE admin SET password = SHA1(?) WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, pass);
            statement.setInt(2, ID);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                result = "3";   //aggiornamento avvenuto
            }
            else
            {
                result = "4";   //problemi nell'aggiornamento
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return result;
    }
}
