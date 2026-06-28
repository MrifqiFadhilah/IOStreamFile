package tugas;
// Npm:2410010281 Nama:Muhammad Rifqi Fadhilah

public class MainTugas {
    public static void main(String[] args) {
        String[] kategori = {"Elektronik", "Pakaian", "Makanan", "Alat Tulis", "Otomotif"};
        System.out.println("=== KATEGORI TOKO ===");
        for (String kat : kategori) {
            System.out.println("- " + kat);
        }
        System.out.println();

        Gudang gudangUtama = new Gudang("barang.txt");
        gudangUtama.tambahBarang(new Barang("Laptop Asus", 8500000, 5));
        gudangUtama.tambahBarang(new Barang("Mouse Wireless", 150000, 12));
        gudangUtama.tambahBarang(new Barang("Keyboard Mekanik", 450000, 8));
        gudangUtama.tambahBarang(new Barang("Monitor 24 Inch", 1750000, 4));
        gudangUtama.tambahBarang(new Barang("Headset Gaming", 350000, 6));

        gudangUtama.tampilkanSemua();
        gudangUtama.simpanKeBerkas();

        System.out.println("\n--------------------------------------------------\n");

        System.out.println("objek gudang baru untuk memuat berkas...");
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();
        
        gudangBaru.tampilkanSemua();
        System.out.println("Total Nilai Persediaan: Rp" + gudangBaru.totalNilai());
    }
}