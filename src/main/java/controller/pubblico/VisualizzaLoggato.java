package controller.pubblico;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpSession;
import model.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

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
        }
        else if (pageName.equals("dettagliOrdine"))
        {
            int IDo = Integer.parseInt(request.getParameter("ID"));

            DettagliOrdineDAO dettagliOrdineDAO = new DettagliOrdineDAO();
            List<DettagliOrdine> listaDettagli = dettagliOrdineDAO.visualizzaTutto(IDo);

            request.setAttribute("listaDettagli", listaDettagli);
            request.setAttribute("IDordine", IDo);
        }
        else if (pageName.equals("scaricaPDF"))
        {
            int IDo = Integer.parseInt(request.getParameter("ID"));
            System.out.println(IDo);
            DettagliOrdineDAO dettagliOrdineDAO = new DettagliOrdineDAO();
            List<DettagliOrdine> listaDettagli = dettagliOrdineDAO.visualizzaTutto(IDo);

            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=\"dettagliOrdine.pdf\"");

            try (PDDocument document = new PDDocument()) {
                PDPage page = new PDPage();
                document.addPage(page);

                // Carica il font personalizzato
                PDType0Font customFont;
                try (FileInputStream fontStream = new FileInputStream(new File("path/to/your/font.ttf"))) {
                    customFont = PDType0Font.load(document, fontStream);
                }

                try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                    contentStream.beginText();
                    contentStream.setFont(customFont, 12);
                    contentStream.newLineAtOffset(25, 750);
                    contentStream.showText("Dettagli Ordine");
                    contentStream.endText();

                    contentStream.beginText();
                    contentStream.setFont(customFont, 12);
                    contentStream.newLineAtOffset(25, 730);
                    for (DettagliOrdine dettaglio : listaDettagli) {
                        contentStream.showText(String.format("ID: %d, Costo Totale: %.2f, Quantita: %d, Costo Singolo: %.2f, Tipo Biglietto: %s, Registrazione: %s",
                                dettaglio.getID(), dettaglio.getCosto(), dettaglio.getQuantita(), dettaglio.getCosto() / dettaglio.getQuantita(), dettaglio.getTipo_Biglietto(), dettaglio.getData_Registrazione()));
                        contentStream.newLineAtOffset(0, -15); // Sposta verso il basso per la prossima riga
                    }
                    contentStream.endText();
                }

                document.save(response.getOutputStream());
            } catch (Exception e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Errore nella generazione del PDF");
            }

            request.setAttribute("listaDettagli", listaDettagli);
            pageName = "dettagliOrdine";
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
