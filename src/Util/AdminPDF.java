/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/**
 *
 * @author Wilson Daniel Avila
 */
public class AdminPDF {
    private String nombreArchivo;
    private String contenido;
    
    public void exportarPDF(String[] headers, Object[][] data, String titulo) {
    Document document = new Document();
    try {
        PdfWriter.getInstance(document, new FileOutputStream("Reportes\\" + nombreArchivo + ".pdf"));
        document.open();
        
         // Agregar el título del reporte
        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, new BaseColor(38,27,178));
        Paragraph title = new Paragraph(titulo, titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(Chunk.NEWLINE);
        
        
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(38,27,178); // gris claro
        PdfPTable table = new PdfPTable(headers.length);
        for (String header : headers) {
            PdfPCell cell = new PdfPCell();
            cell.setBackgroundColor(headerColor); // establece el color de fondo
            cell.setPhrase(new Paragraph(header, font));
            table.addCell(cell);
        }
        for (Object[] row : data) {
            for (Object cellData : row) {
                PdfPCell cell = new PdfPCell();
                cell.setPhrase(new Paragraph(cellData.toString()));
                table.addCell(cell);
            }
        }
        
        document.add(table);
        document.close();
    } catch (DocumentException | FileNotFoundException e) {
        e.printStackTrace();
    }
}
  

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    

}
