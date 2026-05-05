public class Pelanggan {
    private String nama;
    private int noMeja;

    public Pelanggan(String nama, int noMeja){
        this.nama = nama;
        this.noMeja = noMeja;
    }
    
    public String getNama(){
        return nama;
    }
    public int getNoMeja(){
        return noMeja;
    }
    public void infoPelanggan(){
        System.out.println("Nama : " + nama);
        System.out.println("Nomer Meja : " + noMeja);
    }
}
