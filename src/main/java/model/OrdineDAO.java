package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdineDAO {
    private Connessione connessione;

    public OrdineDAO() {
        connessione = new Connessione();
    }

    public List<Ordine> visualizzaTutto()
    {
        List<Ordine> ordini = new ArrayList<>();

        String query = "SELECT o.*, u.username, u.nome, u.cognome, c.ID FROM ordine o " +
                        "JOIN carrello c ON c.IDutente=o.IDutente " +
                        "JOIN utente u ON u.ID=o.IDutente";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            while (resultSet.next())
            {
                int ID = resultSet.getInt("o.ID");
                String codice = resultSet.getString("o.codice");
                double costo_Totale = resultSet.getDouble("o.costo_Totale");
                String note = resultSet.getString("o.note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("o.data_Registrazione");
                int IDutente = resultSet.getInt("IDutente");
                String nome = resultSet.getString("u.nome");
                String cognome = resultSet.getString("u.cognome");
                String username = resultSet.getString("u.username");
                int IDcarrello = resultSet.getInt("c.ID");
                String usabile = resultSet.getString("o.usabile");

                Ordine ordine = new Ordine(ID, codice, costo_Totale, note, dataRegistrazione, IDutente, nome, cognome, username, IDcarrello, usabile);
                ordini.add(ordine);
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return ordini;
    }

    public int creaOrdine(Carrello carrello)
    {
        String query = "INSERT INTO ordine (costo_Totale, note, IDutente) VALUES (?, ?, ?)";

        int ordineID = -1;
        String path = "JJZORD00";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            statement.setDouble(1, carrello.getCosto_Totale());
            statement.setString(2, carrello.getNote());
            statement.setInt(3, carrello.getIDutente());
            statement.executeUpdate();

            try(ResultSet generatedKeys = statement.getGeneratedKeys())
            {
                if (generatedKeys.next())
                {
                    ordineID = generatedKeys.getInt(1);
                }
                else
                {
                    throw new SQLException("Creating order failed, no ID obtained.");
                }
            }

            path += String.valueOf(ordineID);

            String query2 = "UPDATE ordine SET codice=? WHERE ID=?";

            try
            {
                PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
                statement2.setString(1, path);
                statement2.setInt(2, ordineID);
                statement2.executeUpdate();
            }
            catch (SQLException e)
            {
                throw new RuntimeException(e);
            }

        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return ordineID;
    }


    public String effettuaOrdine(int IDc)
    {
        String result = "1";

        DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
        List<DettagliCarrello> dettagliCarrelloList = dettagliCarrelloDAO.visualizzaTutto(IDc);

        if(!dettagliCarrelloList.isEmpty())
        {
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            Carrello carrello =  carrelloDAO.visualizzaTutto(IDc);
            carrelloDAO.svuotaCarrello(IDc);
            carrelloDAO.chiudiConnessione();

            int IDordine = creaOrdine(carrello);

            for(DettagliCarrello dettaglio: dettagliCarrelloList)
            {
                OrdineDAO ordineDAO = new OrdineDAO();
                DettagliOrdineDAO dettagliOrdineDAO = new DettagliOrdineDAO();

                dettagliOrdineDAO.inserisciDettaglioOrdine(IDordine, dettaglio);
            }
        }
        else
        {
            result = "2";   //carrelo vuoto
        }

        return result;
    }

    public List<Ordine> cercaOrdini(int IDu)
    {
        List<Ordine> ordini = new ArrayList<>();

        String query = "SELECT o.*, u.username, u.nome, u.cognome, c.ID FROM ordine o " +
                "JOIN carrello c ON c.IDutente=o.IDutente " +
                "JOIN utente u ON u.ID=o.IDutente " +
                "WHERE o.IDutente = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDu);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            while (resultSet.next())
            {
                int ID = resultSet.getInt("o.ID");
                String codice = resultSet.getString("o.codice");
                double costo_Totale = resultSet.getDouble("o.costo_Totale");
                String note = resultSet.getString("o.note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("o.data_Registrazione");
                int IDutente = resultSet.getInt("IDutente");
                String nome = resultSet.getString("u.nome");
                String cognome = resultSet.getString("u.cognome");
                String username = resultSet.getString("u.username");
                int IDcarrello = resultSet.getInt("c.ID");
                String usabile = resultSet.getString("o.usabile");

                Ordine ordine = new Ordine(ID, codice, costo_Totale, note, dataRegistrazione, IDutente, nome, cognome, username, IDcarrello, usabile);
                ordini.add(ordine);
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return ordini;
    }

    public Ordine visualizzaOrdine(int ID)
    {
        Ordine ordine = null;

        String query = "SELECT o.*, u.username, u.nome, u.cognome, c.ID FROM ordine o " +
                "JOIN carrello c ON c.IDutente=o.IDutente " +
                "JOIN utente u ON u.ID=o.IDutente " +
                "WHERE o.ID = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, ID);
            ResultSet resultSet = statement.executeQuery();  //quando usi select, si usa executequery

            if (resultSet.next())
            {
                String codice = resultSet.getString("o.codice");
                double costo_Totale = resultSet.getDouble("o.costo_Totale");
                String note = resultSet.getString("o.note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("o.data_Registrazione");
                int IDutente = resultSet.getInt("IDutente");
                String nome = resultSet.getString("u.nome");
                String cognome = resultSet.getString("u.cognome");
                String username = resultSet.getString("u.username");
                int IDcarrello = resultSet.getInt("c.ID");

                ordine = new Ordine(ID, codice, costo_Totale, note, dataRegistrazione, IDutente, nome, cognome, username, IDcarrello);
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return ordine;
    }

    public void modificaUsabile(int IDo, String stato)
    {
        String query = "UPDATE ordine SET usabile=? WHERE ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, stato);
            statement.setInt(2, IDo);
            statement.executeUpdate();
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
    }
}
