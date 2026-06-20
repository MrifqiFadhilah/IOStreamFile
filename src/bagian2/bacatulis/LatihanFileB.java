package bagian2.bacatulis;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LatihanFileB {

    public static void main(String[] args) {
        String namaFile = "hari.txt";

        System.out.println("Menulis & Membaca 5 Hari ");
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            writer.write("Senin");
            writer.newLine();
            writer.write("Selasa");
            writer.newLine();
            writer.write("Rabu");
            writer.newLine();
            writer.write("Kamis");
            writer.newLine();
            writer.write("Jumat");
            writer.newLine();
            System.out.println("[Sukses] 5 nama hari berhasil ditulis ke " + namaFile);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis file: " + e.getMessage());
        }

        System.out.println("\nIsi berkas " + namaFile + " saat ini:");
        bacaDanTampilkanFile(namaFile);
        System.out.println();



        System.out.println(" Menambahkan (Append) 2 Hari");
        
        // Kunci untuk append adalah memberikan argumen 'true' pada constructor FileWriter
        try (BufferedWriter appendWriter = new BufferedWriter(new FileWriter(namaFile, true))) {
            appendWriter.write("Sabtu");
            appendWriter.newLine();
            appendWriter.write("Minggu");
            appendWriter.newLine();
            System.out.println("[Sukses] 2 nama hari (Sabtu, Minggu) berhasil ditambahkan.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menambahkan data: " + e.getMessage());
        }


        System.out.println("\nIsi berkas " + namaFile + " setelah append:");
        bacaDanTampilkanFile(namaFile);
        System.out.println();


        System.out.println("Menghitung Jumlah Baris ");
        int jumlahBaris = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            while (reader.readLine() != null) {
                jumlahBaris++;
            }
            System.out.println("Jumlah total baris di dalam berkas " + namaFile + " adalah: " + jumlahBaris + " baris.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menghitung baris: " + e.getMessage());
        }
    }

    private static void bacaDanTampilkanFile(String namaFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println("- " + baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }
}