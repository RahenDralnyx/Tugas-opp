import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counter = 1;

    private int id;
    private String tanggal;
    private double totalHarga;
    private List<MenuItem> items;
    private Customer customer;

    public Order(String tanggal, Customer customer) {
        this.id = counter++;
        this.tanggal = tanggal;
        this.totalHarga = 0;
        this.items = new ArrayList<>();
        this.customer = customer;
    }

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public double hitungTotal() {
        totalHarga = 0;
        for (MenuItem item : items) {
            totalHarga += item.getHarga();
        }
        return totalHarga;
    }

    public void cetakOrder() {
        System.out.println("========== STRUK ORDER ==========");
        System.out.println("Order ID  : " + id);
        System.out.println("Tanggal   : " + tanggal);
        System.out.println("Customer  : " + customer.getNama());
        System.out.println("No. HP    : " + customer.getNoHp());
        System.out.println("---------------------------------");
        System.out.println("Item yang dipesan:");
        for (MenuItem item : items) {
            System.out.println("  - " + item.getNama() + " \t Rp" + item.getHarga());
        }
        System.out.println("---------------------------------");
        System.out.println("Total     : Rp" + hitungTotal());
        System.out.println("=================================");
    }

    public int getId() { return id; }
    public String getTanggal() { return tanggal; }
    public double getTotalHarga() { return totalHarga; }
    public List<MenuItem> getItems() { return items; }
    public Customer getCustomer() { return customer; }

    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
