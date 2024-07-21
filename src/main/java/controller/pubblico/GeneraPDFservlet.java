package controller.pubblico;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.http.HttpSession;
import model.*;
import java.io.IOException;
import java.util.List;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Text;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.element.Image;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;

import java.io.ByteArrayOutputStream;

@WebServlet(name = "PDF-servlet", value = "/PDF-servlet")
public class GeneraPDFservlet extends HttpServlet
{
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int IDo = Integer.parseInt(request.getParameter("IDo"));

        HttpSession session = request.getSession();
        int IDu = (Integer) session.getAttribute("ID");

        DettagliOrdineDAO dettagliOrdineDAO = new DettagliOrdineDAO();
        List<DettagliOrdine> listaDettagli = dettagliOrdineDAO.visualizzaTutto(IDo);

        OrdineDAO ordineDAO = new OrdineDAO();
        Ordine ordine = ordineDAO.visualizzaOrdine(IDo);

        // Creazione del PDF in memoria usando ByteArrayOutputStream
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(byteArrayOutputStream);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Aggiungere contenuto al PDF
        // Intestazione principale
        Text titoloOrdine = new Text("Ordine: ").setFontSize(20).setBold();
        Text codiceOrdine = new Text(ordine.getCodice()).setFontSize(20).setBold();
        Paragraph header = new Paragraph().add(titoloOrdine).add(codiceOrdine).setTextAlignment(TextAlignment.CENTER);
        document.add(header);
        document.add(new Paragraph("\n")); // A capo dopo la prima riga

        // Dettagli Ordine
        document.add(new Paragraph("Dettagli Ordine").setFontSize(18).setBold());
        document.add(new Paragraph("Codice: " + ordine.getCodice()).setFontSize(12));
        document.add(new Paragraph("Costo Totale: " + ordine.getCosto_Totale()).setFontSize(12));
        document.add(new Paragraph("Data : " + ordine.getData_Registrazione()).setFontSize(12));
        document.add(new Paragraph("Nome : " + ordine.getNome_Utente()).setFontSize(12));
        document.add(new Paragraph("Cognome : " + ordine.getCognome_Utente()).setFontSize(12));

        // Dettagli Acquisti
        document.add(new Paragraph("\nAcquisti").setFontSize(18).setBold());
        for (DettagliOrdine dettaglio : listaDettagli)
        {
            document.add(new Paragraph("Tipo Biglietto: " + dettaglio.getTipo_Biglietto()).setFontSize(12));
            document.add(new Paragraph("Quantità: " + dettaglio.getQuantita()).setFontSize(12));
            document.add(new Paragraph("Costo: " + dettaglio.getCosto()).setFontSize(12));
            document.add(new Paragraph("\n"));
        }

        // Aggiungi "JungleJavaZoo" in basso a destra
        Text jungleJavaZoo = new Text("JungleJavaZoo").setFontSize(10).setBold();
        Paragraph footer = new Paragraph(jungleJavaZoo).setTextAlignment(TextAlignment.RIGHT);
        footer.setFixedPosition(pdfDoc.getDefaultPageSize().getWidth() - 150, 20, 110);
        document.add(footer);

        // Aggiungi un'immagine in basso a destra
        String imagePath = getServletContext().getRealPath("/img/aziendale/logo.png");
        ImageData imageData = ImageDataFactory.create(imagePath);
        Image image = new Image(imageData);
        image.setFixedPosition(pdfDoc.getDefaultPageSize().getWidth() - 130, 45, 110);
        document.add(image);

        // Chiudi il documento
        document.close();

        // Imposta la risposta HTTP
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=Ordine-" + ordine.getCodice() + ".pdf");
        response.setContentLength(byteArrayOutputStream.size());

        // Scrivi il PDF al response output stream
        response.getOutputStream().write(byteArrayOutputStream.toByteArray());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
