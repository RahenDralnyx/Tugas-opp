import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    static final String[][] MENU_MAKANAN = {
        {"1", "Nasi Goreng Lemon", "25000", "Nasi"},
        {"2", "Soto Kambing",      "30000", "Sup"},
        {"3", "Mi Bakar",          "22000", "Mie"},
    };

    static final String[][] MENU_MINUMAN = {
        {"4", "Es Teh Manis",  "8000",  "true"},
        {"5", "Jus Alpukat",   "15000", "true"},
        {"6", "Air Mineral",   "5000",  "false"},
    };

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   SISTEM KASIR PEMESANAN       ");
        System.out.println("=================================");

        // Input Customer
        System.out.println("\n--- DATA CUSTOMER ---");
        System.out.print("Nama Customer : ");
        String nama = scanner.nextLine();
        System.out.print("No. HP        : ");
        String noHp = scanner.nextLine();

        Customer customer = new Customer(nama, noHp);
        System.out.println(">> Customer ID: " + customer.getId());

        // Buat Order
        String tanggal = java.time.LocalDate.now().toString();
        Order order = customer.buatOrder(tanggal);
        System.out.println(">> Order ID   : " + order.getId());

        // Tampilkan menu & pilih item
        boolean lanjut = true;
        while (lanjut) {
            tampilkanMenu();
            System.out.print("\nPilih nomor menu (0 = selesai): ");
            int pilihan = Integer.parseInt(scanner.nextLine().trim());

            if (pilihan == 0) {
                if (order.getItems().isEmpty()) {
                    System.out.println("!! Belum ada item yang dipilih!");
                } else {
                    lanjut = false;
                }
            } else {
                MenuItem item = cariMenu(pilihan);
                if (item == null) {
                    System.out.println("!! Menu tidak ditemukan.");
                } else {
                    System.out.print("   Jumlah porsi: ");
                    int qty = Integer.parseInt(scanner.nextLine().trim());
                    for (int i = 0; i < qty; i++) order.tambahItem(item);
                    System.out.println(">> " + item.getNama() + " x" + qty + " ditambahkan.");
                }
            }
        }

        System.out.println();
        order.cetakOrder();
        scanner.close();
    }

    static void tampilkanMenu() {
        System.out.println("\n========== DAFTAR MENU ==========");
        System.out.println("--- Makanan ---");
        for (String[] m : MENU_MAKANAN) {
            System.out.printf("  [%s] %-22s Rp%s%n", m[0], m[1], formatHarga(m[2]));
        }
        System.out.println("--- Minuman ---");
        for (String[] m : MENU_MINUMAN) {
            String dingin = m[3].equals("true") ? "(dingin)" : "(hangat)";
            System.out.printf("  [%s] %-22s Rp%s %s%n", m[0], m[1], formatHarga(m[2]), dingin);
        }
        System.out.println("=================================");
    }

    static String formatHarga(String harga) {
        int angka = Integer.parseInt(harga);
        return String.format("%,d", angka).replace(',', '.');
    }

    static MenuItem cariMenu(int id) {
        for (String[] m : MENU_MAKANAN) {
            if (Integer.parseInt(m[0]) == id)
                return new Food(m[1], Double.parseDouble(m[2]), m[3]);
        }
        for (String[] m : MENU_MINUMAN) {
            if (Integer.parseInt(m[0]) == id)
                return new Drink(m[1], Double.parseDouble(m[2]), Boolean.parseBoolean(m[3]));
        }
        return null;
    }
}