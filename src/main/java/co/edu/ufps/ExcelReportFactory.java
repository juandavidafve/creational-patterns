package co.edu.ufps;

import java.util.List;

public class ExcelReportFactory extends ReportFactory {
    public ExcelReport createReport(List<Product> products, String path) {
        ExcelReport report = new ExcelReport();
        report.save(products, path);
        return report;
    }
}