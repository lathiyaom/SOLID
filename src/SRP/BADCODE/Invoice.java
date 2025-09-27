package SRP.BADCODE;

public class Invoice {
    private Book book;
    private int quantity;
    private double discountrate;
    private double taxRate;
    private double total;

    public Invoice(Book book, int quantity, double discountrate, double taxRate, double total) {
        this.book = book;
        this.quantity = quantity;
        this.discountrate = discountrate;
        this.taxRate = taxRate;
        this.total = this.calculateTotal();
    }

    private double calculateTotal() {
        double price = ((book.price - (book.price * discountrate)) * this.quantity);
        double priceWithTaxes = price * (1 - taxRate);
        return priceWithTaxes;
    }

    public void printInvoice() {
        IO.println(quantity + "X" + book.name + " " + book.price + "$");
        IO.println("Discount Rate" + discountrate);
        IO.println("Tax Rate:" + taxRate);
        IO.println("Total" + total);
    }

    public void saveToFile(String filename) {
        //print the files
    }

}
