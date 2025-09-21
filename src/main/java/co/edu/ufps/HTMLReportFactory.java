package co.edu.ufps;

import java.util.List;

public class HTMLReportFactory extends ReportFactory {
    public HTMLReport createReport(List<Product> products, String path) {
        HTMLReport htmlReport = new HTMLReport();
        htmlReport.save(products, path);
        return htmlReport;
    }
}