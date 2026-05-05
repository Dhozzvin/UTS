public class Kasir {
    private Pelanggan[] daftarPelanggan = new Pelanggan[100];
    private Menu[] daftarMenu = new Menu[100];
    private Transaksi[] daftarTransaksi = new Transaksi[100];

    private int jmlTransaksi = 0;
    private int jmlMenu = 0;
    private int jmlPelanggan = 0;

    public void tambahPelanggan(Pelanggan p) {
        daftarPelanggan[jmlPelanggan] = p;
        jmlPelanggan++;
    }

    public void tambahPesanan(Menu m) {
        daftarMenu[jmlMenu] = m;
        System.out.println(m.getNama() + " ditambahkan ke daftar pesanan.");
        jmlMenu++;
    }

    public void Pesanan(Pelanggan p, Menu m) {
        double harga = m.getHarga();
        Transaksi t = new Transaksi(p, m, harga);
        daftarTransaksi[jmlTransaksi] = t;
        jmlTransaksi++;
    }

    public void tampilkanSemuaTransaksi() {
        double total = 0;
        System.out.println("Daftar Pesanan:");
        for (int i = 0; i < jmlTransaksi; i++) {
            // Mengambil nama menu dari objek menu yang ada di dalam transaksi
            System.out.println("- " + daftarTransaksi[i].getMenu().getNama() + " : Rp" + daftarTransaksi[i].getTotalHarga());
            total += daftarTransaksi[i].getTotalHarga();
        }
        System.out.println("Total Pembayaran : Rp" + total);
    }
}