public class MenuItem {
    private static int counter = 1;

    private int id;
    private String nama;
    private Double harga;

    public MenuItem(String nama, Double harga) {
        this.id = counter++;
        this.nama = nama;
        this.harga = harga;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public Double getHarga() { return harga; }

    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(Double harga) { this.harga = harga; }
}
