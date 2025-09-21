package co.edu.ufps;

public class Product {
    private String name;
    private Integer[] sales;

    public Product() {

    }

    public Product(String name, Integer[] sales) {
        this.name = name;
        this.sales = sales;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer[] getSales() {
        return sales;
    }

    public void setSales(Integer[] sales) {
        this.sales = sales;
    }

    public Integer getTotalSales() {
        int total = 0;

        for (int i = 0; i < this.sales.length; i++) {
            total += this.sales[i];
        }

        return total;
    }

}
