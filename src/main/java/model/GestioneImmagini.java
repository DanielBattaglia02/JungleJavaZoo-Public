package model;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class GestioneImmagini
{
        /*un file(immagine) inviato in una richiesta tramite input type=file
        viene convertito e memorizzato nell'apposita cartella*/
    public String memorizzazioneImmagine(Part filePart, HttpServletRequest request)
    {
        // Ottieni il nome del file
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        ServletContext servletContext = request.getServletContext();
        String uploadPath = servletContext.getRealPath("/img/newsletter");

        // Crea la directory se non esiste
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // Scrivi il file nella directory
        try (InputStream fileContent = filePart.getInputStream())
        {
            Files.copy(fileContent, Paths.get(uploadPath, fileName), StandardCopyOption.REPLACE_EXISTING);
        }
        catch (
                IOException e)
        {
            e.printStackTrace();
        }

        return fileName;
    }
}