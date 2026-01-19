public class Sale {

    private double total = 0;

    public void addItem(double price, int quantity) {
        total += price * quantity;
    }

    public double getTotal() {
        return total;
    }

    public static void main(String[] args) {
        Sale sale = new Sale();
        sale.addItem(5.0, 2);
        sale.addItem(3.0, 1);

        System.out.println("Total Sale Amount: " + sale.getTotal());
    }
}