package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimaleDAO {
    private Connessione connessione;

    public AnimaleDAO() {
        connessione = new Connessione();
    }

    public List<Animale> visualizzaTutto() {
        List<Animale> animali = new ArrayList<>();

        String query = "SELECT a.*, h.nome AS nomeHabitat , s.nome AS nomeSpecie " +
                "FROM animale a " +
                "JOIN habitat h ON a.IDhabitat = h.ID " +
                "JOIN specie s ON a.IDspecie = s.ID";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String img = resultSet.getString("img");
                String nome = resultSet.getString("nome");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDhabitat = resultSet.getInt("IDhabitat");
                String nomeHabitat = resultSet.getString("nomeHabitat");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");

                Animale animale = new Animale(ID, img,nome, note, dataRegistrazione, IDhabitat, nomeHabitat, IDspecie, nomeSpecie);
                animali.add(animale);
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

        return animali;
    }

    public List<Animale> visualizzaAnimaliHabitat(int IDh)
    {
        List<Animale> animali = new ArrayList<>();

        String query = "SELECT a.*, h.nome AS nomeHabitat , s.nome AS nomeSpecie " +
                "FROM animale a " +
                "JOIN habitat h ON a.IDhabitat = h.ID " +
                "JOIN specie s ON a.IDspecie = s.ID " +
                "WHERE a.IDhabitat = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDh);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String img = resultSet.getString("img");
                String nome = resultSet.getString("nome");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDhabitat = resultSet.getInt("IDhabitat");
                String nomeHabitat = resultSet.getString("nomeHabitat");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");

                Animale animale = new Animale(ID, img,nome, note, dataRegistrazione, IDhabitat, nomeHabitat, IDspecie, nomeSpecie);
                animali.add(animale);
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

        return animali;
    }

    public String eliminaSingolo(int id)
    {
        String result = null;

        try
        {
            String query = "DELETE FROM animale WHERE ID = ?";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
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

    public Animale elencoInformazioni(int IDa)
    {
        Animale animale = null;

        String query = "SELECT a.*, h.nome AS nomeHabitat , s.nome AS nomeSpecie " +
                    "FROM animale a " +
                    "JOIN habitat h ON a.IDhabitat = h.ID " +
                    "JOIN specie s ON a.IDspecie = s.ID " +
                    "WHERE a.ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDa);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String img = resultSet.getString("img");
                String nome = resultSet.getString("nome");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDhabitat = resultSet.getInt("IDhabitat");
                String nomeHabitat = resultSet.getString("nomeHabitat");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");

                animale = new Animale(ID, img,nome, note, dataRegistrazione, IDhabitat, nomeHabitat, IDspecie, nomeSpecie);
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

        return animale;
    }

    public String modificaAnimale(int ID, String nome, String img, String note, int IDh)
    {
        String result = null;

        String query = "UPDATE animale SET nome = ?, img = ?, note = ?, IDhabitat = ? WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
            statement.setString(2, img);
            statement.setString(3, note);
            statement.setInt(4, IDh);
            statement.setInt(5, ID);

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

    public String inserisciNuovo(String img, String nome, String note, int IDs, int IDh)
    {
        String result = null;

        try
        {
            String query = "INSERT INTO animale(img, nome, note, IDspecie, IDhabitat) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, img);
            statement.setString(2, nome);
            statement.setString(3, note);
            statement.setInt(4, IDs);
            statement.setInt(5, IDh);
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
