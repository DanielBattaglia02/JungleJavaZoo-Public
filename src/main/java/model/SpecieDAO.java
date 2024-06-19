package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpecieDAO {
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
                //prova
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
}