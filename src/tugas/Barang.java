package tugas;

public class Barang {
    private String nama;
    private double harga;
    private int stok;

    // constructor
    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // getter
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // gubah data 
    public String keBaris() {
        return nama + ";" + harga + ";" + stok;
    }

    // nampilkan informasi 
    public String info() {
        return nama + " (Harga: Rp" + harga + ", Stok: " + stok + ")";
    }
}