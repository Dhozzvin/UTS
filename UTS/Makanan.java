class Makanan extends Menu {
    private String jenisMakanan;

    public Makanan(String nama, double harga, int stock, String jenisMakanan){
        super(nama, harga, stock);
        this.jenisMakanan = jenisMakanan;
    }

    
    @Override
    public void tampilkanMenu(){
        System.out.println("Nama : " + getNama());
        System.out.println("Harga : " + getHarga());
        System.out.println("Stock : " + getStock());
        System.out.println("Jenis : " + jenisMakanan);
    }


    
}
