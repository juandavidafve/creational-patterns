package co.edu.ufps;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.List;

public class PDFReport implements Report {
    public void save(List<Product> products, String path) {

        String dest = path + ".pdf";

        try {
            // Document creation
            PdfWriter writer = new PdfWriter(dest);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            document.add(new Paragraph("Fecha de generación: " + LocalDate.now()));

            Paragraph title = new Paragraph("Reporte de Ventas")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(18);
            document.add(title);

            document.add(new Paragraph("Detalle de ventas")
                    .setBold()
                    .setFontSize(14));

            int monthsQuantity = products.get(0).getSales().length;
            String[] months = MonthHelper.getLastMonths(monthsQuantity);

            Table table = new Table(monthsQuantity + 2); // +2 for name and total columns

            // Header
            table.addHeaderCell(new Cell().add(new Paragraph(""))); // First cell empty

            for (int i = 0; i < monthsQuantity; i++) {
                table.addHeaderCell(new Cell().add(new Paragraph(months[i]).setBold()));
            }

            table.addHeaderCell(new Cell().add(new Paragraph("Total").setBold()));

            // Body
            for (Product product : products) {
                table.addCell(new Cell()
                        .add(new Paragraph(product.getName()).setBold()));

                for (int i = 0; i < product.getSales().length; i++) {
                    table.addCell(new Cell().add(new Paragraph(product.getSales()[i].toString())));
                }

                table.addCell(new Cell().add(new Paragraph(product.getTotalSales().toString())));
            }
            document.add(table);

            document.close();

            System.out.println("Reporte PDF creado en " + dest);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: No se puede generar el reporte PDF en la ruta solicitada.");
        }
    }
}