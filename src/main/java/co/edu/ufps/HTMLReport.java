package co.edu.ufps;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

public class HTMLReport implements Report {
    public void save(List<Product> products, String path) {

        String dest = path + ".html";

        // Document creation
        Document doc = Document.createShell("");
        doc.title("Reporte de ventas");
        doc.head().appendElement("link").attr("rel", "stylesheet").attr("href",
                "https://cdn.jsdelivr.net/gh/digitallytailored/classless@latest/classless.min.css");
        doc.head().appendElement("meta").attr("charset", "utf-8");
        doc.head().appendElement("style")
                .text("h1 {text-align: center} table, thead, tbody {display: block} tr {display: grid; grid-auto-flow: column; grid-auto-columns: 1fr}");

        Element body = doc.body();

        Element dateInfo = body.appendElement("dl");

        dateInfo.appendElement("dt").text("Fecha de generación:");
        dateInfo.appendElement("dd").text(LocalDate.now().toString());

        body.appendElement("h1").text("Reporte de Ventas");

        body.appendElement("h2").text("Detalle de ventas");

        // Table creation
        Element table = body.appendElement("table");

        // Header
        Element tableHeader = table.appendElement("thead").appendElement("tr");
        tableHeader.appendElement("th"); // First cell empty

        int monthsQuantity = products.get(0).getSales().length;
        String[] months = MonthHelper.getLastMonths(monthsQuantity);

        for (int i = 0; i < monthsQuantity; i++) {
            tableHeader.appendElement("th").text(months[i]);
        }

        tableHeader.appendElement("th").text("Total");

        // Body
        Element tableBody = table.appendElement("tbody");

        for (Product product : products) {
            Element tableRow = tableBody.appendElement("tr");
            tableRow.appendElement("th").text(product.getName()).attr("style", "color: var(--heading-color)");

            for (int i = 0; i < product.getSales().length; i++) {
                tableRow.appendElement("td").text(product.getSales()[i].toString());
            }

            tableRow.appendElement("td").text(product.getTotalSales().toString());
        }

        // Write to file
        try {
            Files.writeString(Paths.get(dest), doc.outerHtml(), StandardCharsets.UTF_8);
            System.out.println("Reporte HTML creado en " + dest);
        } catch (IOException e) {
            System.out.println("ERROR: No se puede generar el reporte HTML en la ruta solicitada.");
        }
    }
}