class Minuman extends Menu {
    private String suhuMinuman;
    private String tipeMinuman;

    public Minuman(String nama, double harga, int stock, String suhuMinuman, String tipeMinuman){
        super(nama, harga, stock);
        this.suhuMinuman = suhuMinuman;
        this.tipeMinuman = tipeMinuman;
    }

    @Override
    public void tampilkanMenu(){
        System.out.println("Nama : " + getNama());
        System.out.println("Harga : " + getHarga());
        System.out.println("Stock : " + getStock());
        System.out.println("Suhu : " + suhuMinuman);
        System.out.println("Tipe : " + tipeMinuman);
    }


    
}
