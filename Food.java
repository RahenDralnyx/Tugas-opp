public class Food extends MenuItem {
    private String jenisMakanan;

    public Food(String nama, Double harga, String jenisMakanan) {
        super(nama, harga);
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() { return jenisMakanan; }
    public void setJenisMakanan(String jenisMakanan) { this.jenisMakanan = jenisMakanan; }
}
