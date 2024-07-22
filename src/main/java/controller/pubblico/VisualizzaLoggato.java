package controller.pubblico;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpSession;
import model.*;
import java.io.IOException;
import java.util.List;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;


import java.io.ByteArrayOutputStream;
import java.io.IOException;

@WebServlet(name="visualizza-loggato", value="/visualizza-loggato")
public class VisualizzaLoggato extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pageName = request.getParameter("pageName");

        if(pageName.equals("cronologiaOrdini"))
        {
            HttpSession session = request.getSession();;

            OrdineDAO ordineDAO = new OrdineDAO();
            List<Ordine> listaOrdini = ordineDAO.cercaOrdini((Integer) session.getAttribute("ID"));

            request.setAttribute("listaOrdini", listaOrdini);
            request.setAttribute("title", "Lista ordini");
        }
        else if (pageName.equals("dettagliOrdine"))
        {
            int IDo = Integer.parseInt(request.getParameter("ID"));

            DettagliOrdineDAO dettagliOrdineDAO = new DettagliOrdineDAO();
            List<DettagliOrdine> listaDettagli = dettagliOrdineDAO.visualizzaTutto(IDo);

            request.setAttribute("listaDettagli", listaDettagli);
            request.setAttribute("IDordine", IDo);
            request.setAttribute("IDordine", IDo);
            request.setAttribute("title", "Dettagli ordine");
        }
        else if (pageName.equals("areaRiservata"))
        {
            request.setAttribute("title", "Area riservata");
        }

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.jsp?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
