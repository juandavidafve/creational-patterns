package co.edu.ufps;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReport implements Report {
    public void save(List<Product> products, String path) {
        String dest = path + ".xlsx";

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Reporte");

        int monthsQuantity = products.get(0).getSales().length;
        String[] months = MonthHelper.getLastMonths(monthsQuantity);

        // Header
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0); // Empty cell

        for (int i = 0; i < monthsQuantity; i++) {
            headerRow.createCell(i + 1).setCellValue(months[i]); // +1 because the empty cell is the first
        }

        headerRow.createCell(monthsQuantity + 1).setCellValue("Total");

        // Body

        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            Row row = sheet.createRow(i + 1); // +1 because the header is the first row

            row.createCell(0).setCellValue(product.getName());

            for (int j = 0; j < product.getSales().length; j++) {
                row.createCell(j + 1).setCellValue(product.getSales()[j]);

                // Show totals by product using a SUM formula
                int rowIndexExcel = i + 2; // +2 because Excel rows start at 1 and header is row 1
                String formula = "SUM(B" + rowIndexExcel + ":" +
                        CellReference.convertNumToColString(monthsQuantity) + rowIndexExcel + ")";
                row.createCell(monthsQuantity + 1).setCellFormula(formula);
            }
        }

        // Show totals by month using a SUM formula
        Row rowTotals = sheet.createRow(products.size() + 1);
        rowTotals.createCell(0).setCellValue("Total");

        for (int i = 0; i < monthsQuantity + 1; i++) { // + 1 for the totals by product column
            String colLetter = CellReference.convertNumToColString(i + 1);
            String formula = "SUM(" + colLetter + "2:" + colLetter + (products.size() + 1) + ")";
            rowTotals.createCell(i + 1).setCellFormula(formula);
        }

        // Auto-size columns
        for (int i = 0; i < monthsQuantity + 2; i++) { // +2 for name and total columns
            sheet.autoSizeColumn(i);
        }

        // Write to file
        try {
            FileOutputStream fileOut = new FileOutputStream(dest);
            workbook.write(fileOut);
            workbook.close();
            System.out.println("Reporte excel creado en " + dest);
        } catch (IOException e) {
            System.out.println("ERROR: No se puede generar el reporte PDF en la ruta solicitada.");
        }
    }
}