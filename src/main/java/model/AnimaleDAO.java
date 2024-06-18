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
                String nome = resultSet.getString("nome");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDhabitat = resultSet.getInt("IDhabitat");
                String nomeHabitat = resultSet.getString("nomeHabitat");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");

                Animale animale = new Animale(ID, nome, note, dataRegistrazione, IDhabitat, nomeHabitat, IDspecie, nomeSpecie);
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
            String query = "DELETE FROM animale WHERE ID=?";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                result = "1";   //eliminazione avvenuta con successo
            }
            else
            {
                result = "2";   //problemi nell'eliminazione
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
