package co.edu.ufps;

import java.util.List;

public class PDFReportFactory extends ReportFactory {
    public PDFReport createReport(List<Product> products, String path) {
        PDFReport pdfReport = new PDFReport();
        pdfReport.save(products, path);
        return pdfReport;
    }
}