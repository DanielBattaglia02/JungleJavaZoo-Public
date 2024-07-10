package controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AdminDAO;
import model.CarrelloDAO;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name="chiamate-ajax", value="/chiamate-ajax")
public class ChiamateAjax extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String extraParam = request.getParameter("extraParam");

        if (extraParam.equals("note-carrello"))
        {
            int ID = Integer.parseInt(request.getParameter("IDcarrello"));
            String note = request.getParameter("note");

            try
            {
                CarrelloDAO carrelloDAO = new CarrelloDAO();
                carrelloDAO.modificaNote(note, ID);
                carrelloDAO.chiudiConnessione();
                response.setStatus(HttpServletResponse.SC_OK);
            }
            catch (Exception e)
            {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                e.printStackTrace(); // Stampa l'eccezione per il debugging
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
