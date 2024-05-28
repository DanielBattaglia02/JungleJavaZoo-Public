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
}
