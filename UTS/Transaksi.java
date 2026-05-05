public class Transaksi {
    private double totalHarga;
    private Pelanggan pelanggan;
    private Menu menu;

    public Transaksi(Pelanggan p, Menu m, double totalHarga) {
        this.pelanggan = p;
        this.menu = m;
        this.totalHarga = totalHarga;
    }

    public Menu getMenu() {
        return menu;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void infoHarga() {
        System.out.println("Total Biaya : " + totalHarga);
    }
}