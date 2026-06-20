package bagian1.berkas;
import java.io.File;
import java.io.IOException;

public class LatihanfileA {

    public static void main(String[] args) {
        
        // cek file 'laporan.txt'
        System.out.println("--- Soal 1 ---");
        File fileLaporan = new File("laporan.txt");
        
        if (fileLaporan.exists()) {
            System.out.println("Berkas 'laporan.txt' ditemukan.");
            System.out.println("Ukuran berkas: " + fileLaporan.length() + " byte");
        } else {
            System.out.println("Berkas 'laporan.txt' tidak ditemukan.");
        }
        
        System.out.println();

        // folder 'arsip'
        System.out.println("--- Soal 2 ---");
        File folderArsip = new File("arsip");
        
        // baca nilai boolean kembalian dari mkdir()
        boolean isFolderCreated = folderArsip.mkdir();
        
        if (isFolderCreated) {
            System.out.println("Berhasil: Folder 'arsip' telah dibuat.");
        } else {
            // Gagal bisa karena folder sudah ada atau masalah izin (permission)
            System.out.println("Gagal: Folder 'arsip' tidak dapat dibuat (mungkin sudah ada).");
        }
        
        System.out.println(); // Jeda baris

        // membuat dan menghapus 'sementara.txt'
        System.out.println("--- Soal 3 ---");
        File fileSementara = new File("sementara.txt");
        
        try {
            if (fileSementara.createNewFile()) {
                System.out.println("Berkas 'sementara.txt' berhasil dibuat.");
            }
            System.out.println("Status keberadaan berkas (sebelum): " + fileSementara.exists());
            
            if (fileSementara.delete()) {
                System.out.println("Berkas 'sementara.txt' berhasil dihapus.");
            } else {
                System.out.println("Gagal menghapus berkas.");
            }
            
            System.out.println("Status keberadaan berkas (sesudah): " + fileSementara.exists());
            
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan I/O: " + e.getMessage());
        }
    }
}