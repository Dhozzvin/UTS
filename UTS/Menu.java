public abstract class Menu{
    private String nama;
    private double harga;
    private int stock;

    public Menu(String nama, double harga, int stock){
        this.nama = nama;
        this.harga = harga;
        this.stock = stock;
    }
    public String getNama(){
        return nama;
    }
    public double getHarga(){
        return harga;
    }
    public int getStock(){
        return stock;
    }
    public abstract void tampilkanMenu();
}