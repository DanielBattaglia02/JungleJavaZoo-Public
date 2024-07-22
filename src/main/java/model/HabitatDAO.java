package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HabitatDAO {
    private Connessione connessione;

    public HabitatDAO() {
        connessione = new Connessione();
    }

    public List<Habitat> visualizzaTutto()
    {
        List<Habitat> habitatList = new ArrayList<>();

        String query = "select h.*, count(a.id) as num_Animali, ar.nome AS nomeArea, s.nome AS nomeSpecie " +
                        "from habitat h " +
                        "LEFT JOIN animale a on h.id = a.idhabitat " +
                        "JOIN area ar ON h.IDarea = ar.ID " +
                        "JOIN specie s ON h.IDspecie = s.ID " +
                        "group by h.id " +
                        "order by h.id";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String img = resultSet.getString("img");
                String nome = resultSet.getString("nome");
                String descrizione = resultSet.getString("descrizione");
                int numMaxAnimali = resultSet.getInt("num_Max_Animali");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDarea = resultSet.getInt("IDarea");
                String nomeArea = resultSet.getString("nomeArea");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");
                int num_Animali = resultSet.getInt("num_Animali");

                Habitat habitat = new Habitat(ID, img, nome, descrizione, numMaxAnimali, note, dataRegistrazione, IDarea, nomeArea, IDspecie, nomeSpecie, num_Animali);
                habitatList.add(habitat);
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

        return habitatList;
    }

    public String eliminaSingolo(int id)
    {
        String result = null;

        try
        {
            String query = "DELETE FROM animale WHERE IDhabitat = ?";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();

            String query2 = "DELETE FROM habitat WHERE ID = ?";

            PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
            statement2.setInt(1, id);
            int rowsAffected2 = statement2.executeUpdate();

            if (rowsAffected2 > 0)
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

    public Habitat elencoInformazioni(int IDh)
    {
        Habitat habitat = null;

        String query = "select h.*, count(a.id) as num_Animali, ar.nome AS nomeArea, s.nome AS nomeSpecie " +
                "from habitat h " +
                "LEFT JOIN animale a on h.id = a.idhabitat " +
                "JOIN area ar ON h.IDarea = ar.ID " +
                "JOIN specie s ON h.IDspecie = s.ID " +
                "WHERE h.ID=? " +
                "group by h.id";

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
                String descrizione = resultSet.getString("descrizione");
                int numMaxAnimali = resultSet.getInt("num_Max_Animali");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDarea = resultSet.getInt("IDarea");
                String nomeArea = resultSet.getString("nomeArea");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");
                int num_Animali = resultSet.getInt("num_Animali");

                habitat = new Habitat(ID, img, nome, descrizione, numMaxAnimali, note, dataRegistrazione, IDarea, nomeArea, IDspecie, nomeSpecie, num_Animali);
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

        return habitat;
    }

    public String modificaHabitat(int ID, String nome, String img, String note, String descrizione, int numMax)
    {
        String result = null;

        String query = "UPDATE habitat SET nome = ?, img = ?, note = ?, descrizione = ?, num_Max_Animali = ? WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
            statement.setString(2, img);
            statement.setString(3, note);
            statement.setString(4, descrizione);
            statement.setInt(5, numMax);
            statement.setInt(6, ID);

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

    public String inserisciNuovo(String nome, String img, String descrizione, String note, int numMax, int IDa, int IDs)
    {
        String result = null;

        try
        {
            String query = "INSERT INTO habitat(nome, img, descrizione, note, num_Max_Animali, IDarea, IDspecie) VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, nome);
            statement.setString(2, img);
            statement.setString(3, descrizione);
            statement.setString(4, note);
            statement.setInt(5, numMax);
            statement.setInt(6, IDa);
            statement.setInt(7, IDs);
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
