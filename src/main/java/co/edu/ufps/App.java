package co.edu.ufps;

import java.util.Scanner;

public class App {
    private static Controller controller = new Controller();
    private static Scanner scanner = new Scanner(System.in);
    private static String[] months;

    public static void main(String[] args) {
        System.out.println("Ingrese el número de meses a reportar");
        months = MonthHelper.getLastMonths(scanner.nextInt());

        while (true) {
            showMainMenu();
        }
    }

    public static void showMainMenu() {
        System.out.println("Seleccione una opción:");
        System.out.println("1) Agregar producto");
        System.out.println("2) Generar reporte");
        System.out.println("3) Salir");

        int option = scanner.nextInt();
        scanner.nextLine();

        if (option == 1) {
            showProductMenu();
        } else if (option == 2) {
            showReportMenu();
        } else if (option == 3) {
            scanner.close();
            System.exit(0);
        }
    }

    public static void showProductMenu() {
        System.out.println("Ingrese el nombre del producto");
        String name = scanner.nextLine();

        Integer[] sales = new Integer[months.length];

        for (int i = 0; i < months.length; i++) {
            System.out.println("Ingrese las ventas del mes " + months[i]);
            sales[i] = scanner.nextInt();
            scanner.nextLine();
        }

        controller.addProduct(name, sales);
    }

    public static void showReportMenu() {
        System.out.println("Ruta de la carpeta en donde se va a guardar el reporte:");
        System.out.println("ENTER para el valor por defecto (La carpeta actual)");
        String path = scanner.nextLine();

        if (path.length() == 0) {
            path = ".";
        }

        System.out.println("Seleccione un tipo de reporte:");
        System.out.println("1) HTML");
        System.out.println("2) PDF");
        System.out.println("3) Excel");
        System.out.println("4) Todos");
        System.out.println("5) Atrás");

        int option = scanner.nextInt();
        scanner.nextLine();

        try {
            if (option > 0 && option < 4) {
                controller.createReport(option, path);
            } else if (option == 4) {
                for (int i = 1; i < 4; i++) {
                    controller.createReport(i, path);
                }
            }
        } catch (RuntimeException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

}
