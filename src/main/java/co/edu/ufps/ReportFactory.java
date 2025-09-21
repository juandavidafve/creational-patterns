package co.edu.ufps;

import java.util.List;

public abstract class ReportFactory {
    public abstract Report createReport(List<Product> products, String path);
}