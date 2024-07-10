package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AreaDAO
{
    private Connessione connessione;
    public AreaDAO()
    {
        connessione = new Connessione();
    }

    public List<Area> visualizzaTutto()
    {
        List<Area> aree = new ArrayList<>();

        String query = "SELECT * FROM area";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String nome = resultSet.getString("nome");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                Area area = new Area(ID, nome, note, dataRegistrazione);
                aree.add(area);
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

        return aree;
    }

    public String eliminaSingolo(int id)
    {
        String result = null;

        try
        {
            String query = "DELETE FROM animale WHERE IDhabitat IN (select ID FROM habitat WHERE IDarea =?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();

            String query2 = "DELETE FROM habitat WHERE IDarea = ?";

            PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
            statement2.setInt(1, id);
            statement2.executeUpdate();

            String query3 = "DELETE FROM area WHERE ID=?";

            PreparedStatement statement3 = connessione.getConnection().prepareStatement(query3);
            statement3.setInt(1, id);
            int rowsAffected3 = statement3.executeUpdate();

            if (rowsAffected3 > 0)
            {
                result = "0";   //eliminazione avvenuta con successo
            }
            else
            {
                result = "1";   //problemi nell'eliminazione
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

    public Area elencoInformazioni(int IDa)
    {
        Area area = null;

        String query = "SELECT * FROM area WHERE ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDa);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String nome = resultSet.getString("nome");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                area = new Area(ID, nome, note, dataRegistrazione);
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

        return area;
    }

    public String modificaArea(int ID, String nome, String note)
    {
        String result = null;

        String query = "UPDATE area SET nome = ?, note = ? WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
            statement.setString(2, note);
            statement.setInt(3, ID);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                result = "2";   //aggiornamento avvenuto
            }
            else
            {
                result = "3";   //problemi nell'aggiornamento
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return result;
    }

    public String inserisciNuovo(String nome, String note)
    {
        String result = null;

        try
        {
            String query = "INSERT INTO area(nome, note) VALUES (?, ?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
            statement.setString(2, note);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                result = "4";   //inserimento avvenuto con successo
            }
            else
            {
                result = "5";   //problemi nell'inserimento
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
}
