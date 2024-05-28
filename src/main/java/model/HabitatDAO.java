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

        String query = "SELECT h.*, a.nome AS nomeArea, s.nome AS nomeSpecie, th.nome AS nomeTipologiaHabitat " +
                "FROM habitat h " +
                "JOIN area a ON h.IDarea = a.ID " +
                "JOIN specie s ON h.IDspecie = s.ID " +
                "JOIN tipologia_habitat th ON h.IDtipologia_Habitat = th.ID";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String stato = resultSet.getString("stato");
                String nome = resultSet.getString("nome");
                String descrizione = resultSet.getString("descrizione");
                int numMaxAnimali = resultSet.getInt("num_Max_Animali");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDarea = resultSet.getInt("IDarea");
                String nomeArea = resultSet.getString("nomeArea");
                int IDspecie = resultSet.getInt("IDspecie");
                String nomeSpecie = resultSet.getString("nomeSpecie");
                int IDtipologiaHabitat = resultSet.getInt("IDtipologia_Habitat");
                String nomeTipologiaHabitat = resultSet.getString("nomeTipologiaHabitat");

                Habitat habitat = new Habitat(ID, stato, nome, descrizione, numMaxAnimali, note, dataRegistrazione, IDarea, nomeArea, IDspecie, nomeSpecie, IDtipologiaHabitat, nomeTipologiaHabitat);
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
}
