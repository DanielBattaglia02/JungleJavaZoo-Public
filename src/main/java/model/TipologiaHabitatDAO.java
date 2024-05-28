package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipologiaHabitatDAO
{
    private Connessione connessione;

    public TipologiaHabitatDAO()
    {
        connessione = new Connessione();
    }

    public List<TipologiaHabitat> visualizzaTutto()
    {
        List<TipologiaHabitat> tipologiaHabitatList = new ArrayList<>();

        String query = "SELECT * FROM tipologia_habitat";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                String nome = resultSet.getString("nome");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                TipologiaHabitat tipologiaHabitat = new TipologiaHabitat(ID, nome, dataRegistrazione);
                tipologiaHabitatList.add(tipologiaHabitat);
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
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return tipologiaHabitatList;
    }
}
