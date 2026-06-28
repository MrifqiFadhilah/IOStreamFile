package bagian3.kontak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BukuKontak {
    // ArrayList yang menampung objek bertipe Kontak
    private ArrayList<Kontak> daftar = new ArrayList<>();
    private String namaBerkas;
    
    public BukuKontak(String namaBerkas) {
        this.namaBerkas = namaBerkas;
    }
    
    // Menambah satu kontak ke koleksi
    public void tambahKontak(Kontak kontak) {
        daftar.add(kontak);
    }
    
    // Menampilkan seluruh koleksi beserta nomor urut
    public void tampilkanSemua() {
        System.out.println("== Daftar Kontak ==");
        for (int i = 0; i < daftar.size(); i++) {
            Kontak k = daftar.get(i);
            System.out.println((i + 1) + ". " + k.info());
        }
    }
    
    // Menyimpan seluruh kontak ke berkas, satu kontak per baris
    public void simpanKeBerkas() {
        try (PrintWriter penulis = new PrintWriter(new FileWriter(namaBerkas))) {
            for (Kontak k : daftar) {
                penulis.println(k.keBaris());
            }
            System.out.println("Kontak disimpan ke " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }
    
    // Membaca kembali kontak dari berkas ke dalam ArrayList (Disesuaikan Soal 2)
    public void muatDariBerkas() {
        daftar.clear();
        try (BufferedReader pembaca = new BufferedReader(new FileReader(namaBerkas))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                String[] bagian = baris.split(";");
                // Diubah menjadi panjang 3 untuk memuat nama, nomor, dan email
                if (bagian.length == 3) {
                    daftar.add(new Kontak(bagian[0], bagian[1], bagian[2]));
                }
            }
            System.out.println("Kontak dimuat dari " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal memuat: " + e.getMessage());
        }
    }

    public int jumlahKontak() {
        return daftar.size();
    }

    // Soal 1: Mencari kontak berdasarkan nama
    public void cariKontak(String nama) {
        System.out.println("== Hasil Pencarian: " + nama + " ==");
        boolean ditemukan = false;
        for (Kontak k : daftar) {
            // Menggunakan equalsIgnoreCase agar pencarian tidak sensitif huruf kapital
            if (k.getNama().equalsIgnoreCase(nama)) {
                System.out.println("Ditemukan -> " + k.info());
                ditemukan = true;
                break; // Hentikan pencarian jika sudah ketemu
            }
        }
        if (!ditemukan) {
            System.out.println("Kontak dengan nama \"" + nama + "\" tidak ditemukan.");
        }
    }

    // Soal 3: Menghapus kontak berdasarkan nama, lalu simpan otomatis ke berkas
    public void hapusKontak(String nama) {
        boolean berhasilDihapus = false;
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).getNama().equalsIgnoreCase(nama)) {
                daftar.remove(i);
                berhasilDihapus = true;
                System.out.println("Kontak \"" + nama + "\" berhasil dihapus.");
                break;
            }
        }
        
        if (berhasilDihapus) {
            simpanKeBerkas(); // Perubahan langsung disimpan ke berkas teks
        } else {
            System.out.println("Gagal menghapus: Kontak \"" + nama + "\" tidak ditemukan.");
        }
    }
}