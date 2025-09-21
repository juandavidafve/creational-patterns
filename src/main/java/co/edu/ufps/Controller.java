package co.edu.ufps;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Controller {
    private List<Product> products = new ArrayList<Product>();

    public Controller() {
    }

    public void addProduct(String name, Integer[] sales) {
        Product product = new Product(name, sales);
        products.add(product);
    }

    public void createReport(Integer type, String path) {
        Map<Number, ReportFactory> factories = Map.ofEntries(
                Map.entry(1, new HTMLReportFactory()),
                Map.entry(2, new PDFReportFactory()),
                Map.entry(3, new ExcelReportFactory()));

        ReportFactory factory = factories.get(type);

        if (factory == null) {
            throw new RuntimeException("Tipo de reporte inválido");
        }

        if (products.size() == 0) {
            throw new RuntimeException("El listado de productos está vacío");
        }

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = today.format(formatter);

        factory.createReport(products, path + "/report-" + formattedDate);
    }

}
