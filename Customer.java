import java.util.ArrayList;
import java.util.List;

public class Customer {
    private static int counter = 1;

    private int id;
    private String nama;
    private String noHp;
    private List<Order> order;

    public Customer(String nama, String noHp) {
        this.id = counter++;
        this.nama = nama;
        this.noHp = noHp;
        this.order = new ArrayList<>();
    }

    public Order buatOrder(String tanggal) {
        Order newOrder = new Order(tanggal, this);
        order.add(newOrder);
        return newOrder;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }
    public List<Order> getOrder() { return order; }

    public void setNama(String nama) { this.nama = nama; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
}
