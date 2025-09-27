package SRP.GOODCODE;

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

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getDiscountrate() {
        return discountrate;
    }

    public void setDiscountrate(double discountrate) {
        this.discountrate = discountrate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    private double calculateTotal() {
        double price = ((book.price - (book.price * discountrate)) * this.quantity);
        double priceWithTaxes = price * (1 - taxRate);
        return priceWithTaxes;
    }

}
