public class Drink extends MenuItem {
    private Boolean dingin;

    public Drink(String nama, Double harga, Boolean dingin) {
        super(nama, harga);
        this.dingin = dingin;
    }

    public Boolean getDingin() { return dingin; }
    public void setDingin(Boolean dingin) { this.dingin = dingin; }
}
