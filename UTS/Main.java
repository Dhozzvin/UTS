import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Kasir kasir = new Kasir();
        
        Menu[] daftar;
        Menu[] daftarMakanan = {
            new Makanan("Sosis", 5000, 20, "Fast Food"),
            new Makanan("Soup", 2000, 10, "HomeFood")
        };
        Menu[] daftarMinuman = {
            new Minuman("Americano", 1000, 20, "Panas", "Coffe"),
            new Minuman("Latte", 2000, 10, "Dingin", "Coffe")
        };

        System.out.print("Nama Pelanggan: "); 
        String namaPelanggan = input.nextLine();
        System.out.print("No Meja: "); 
        int noMeja = input.nextInt();
        input.nextLine(); // Membersihkan buffer

        Pelanggan person = new Pelanggan(namaPelanggan, noMeja);
        kasir.tambahPelanggan(person);

        boolean loop = true;
        while (loop) {
            System.out.println("\nJenis menu\n1. Makanan\n2. Minuman");
            System.out.print("Opsi: "); 
            int opsi = input.nextInt();
            input.nextLine(); // Membersihkan buffer

            if (opsi == 1) {
                daftar = daftarMakanan;
            } else if (opsi == 2) {
                daftar = daftarMinuman;
            } else {
                System.out.println("Opsi tidak valid.");
                continue;
            }

            System.out.println("--- Daftar Menu ---");
            for (int i = 0; i < daftar.length; i++) {
                daftar[i].tampilkanMenu();
                System.out.println("-------------------");
            }

            System.out.print("Masukkan nama menu yang ingin dipesan: ");
            String namaMenuPilihan = input.nextLine();
            
            boolean ditemukan = false;
            for (int i = 0; i < daftar.length; i++) {
                if (daftar[i].getNama().equalsIgnoreCase(namaMenuPilihan)) {
                    kasir.tambahPesanan(daftar[i]);
                    kasir.Pesanan(person, daftar[i]);
                    ditemukan = true;
                    break;
                }
            }
            
            if (!ditemukan) {
                System.out.println("Menu tidak ditemukan!");
            }

            System.out.print("Ingin menambah Pesanan? (true/false): ");
            loop = input.nextBoolean();
            input.nextLine(); // Membersihkan buffer
        }

        // Menampilkan ringkasan di akhir
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        person.infoPelanggan();
        kasir.tampilkanSemuaTransaksi();
    }
}