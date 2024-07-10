package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpecieDAO
{
    private Connessione connessione;

    public SpecieDAO() {
        connessione = new Connessione();
    }

    public List<Specie> visualizzaTutto()
    {
        List<Specie> specieList = new ArrayList<>();

        String query = "SELECT * FROM specie";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String nome = resultSet.getString("nome");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                Specie specie = new Specie(ID, nome, dataRegistrazione);
                specieList.add(specie);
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

        return specieList;
    }

    public String eliminaSingolo(int id)
    {
        String result = null;

        try
        {
            String query = "DELETE FROM animale WHERE IDspecie = ?";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();

            String query2 = "DELETE FROM habitat WHERE IDspecie = ?";

            PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
            statement2.setInt(1, id);
            statement2.executeUpdate();

            String query3 = "DELETE FROM specie WHERE ID=?";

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

    public Specie elencoInformazioni(int IDa)
    {
        Specie specie = null;

        String query = "SELECT * FROM specie WHERE ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDa);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String nome = resultSet.getString("nome");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                specie = new Specie(ID, nome, dataRegistrazione);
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

        return specie;
    }

    public String modificaSpecie(int ID, String nome)
    {
        String result = null;

        String query = "UPDATE specie SET nome = ? WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
            statement.setInt(2, ID);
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

    public String inserisciNuovo(String nome)
    {
        String result = null;

        try
        {
            String query = "INSERT INTO specie(nome) VALUES (?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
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