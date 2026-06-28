package bagian3.kontak;

public class MainKontak {
    public static void main(String[] args) {
    // Membuat objek pengelola dan mengisinya
        BukuKontak buku = new BukuKontak("kontak.txt");
        buku.tambahKontak(new Kontak("Andi", "0811111", "andi010@email.com"));
        buku.tambahKontak(new Kontak("Budi", "0822222", "bidu210@email.com"));
        buku.tambahKontak(new Kontak("Citra", "0833333","citra310@email.com"));

        buku.tampilkanSemua();
        buku.simpanKeBerkas();

        System.out.println();
        
        buku.cariKontak("Budi");
        buku.cariKontak("Danu");
        
        System.out.println();
        
        buku.hapusKontak("Andi");
        
        System.out.println();        

        // Objek baru yang kosong, lalu memuat dari berkas

        BukuKontak bukuLain = new BukuKontak("kontak.txt");
        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();
        System.out.println("Jumlah kontak: " + bukuLain.jumlahKontak());
    }
}