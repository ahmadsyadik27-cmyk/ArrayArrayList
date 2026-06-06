package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    // Menyimpan koleksi objek Mahasiswa
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    // Method menambah mahasiswa
    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
        System.out.println("Berhasil menambahkan: " + mhs.getNama());
    }

    // Method menghitung rata-rata nilai kelas
    public double hitungRataRata() {
        if (daftarMahasiswa.isEmpty()) {
            return 0;
        }
        
        double total = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            total += mhs.getNilai(); // Menjumlahkan semua nilai
        }
        return total / daftarMahasiswa.size();
    }

    // Method menghitung jumlah mahasiswa yang lulus
    public int jumlahLulus() {
        int hitung = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.lulus()) { // Memanggil method lulus() dari objek Mahasiswa
                hitung++;
            }
        }
        return hitung;
    }

    // Method mengembalikan jumlah total mahasiswa saat ini
    public int getJumlahMahasiswa() {
        return daftarMahasiswa.size();
    }

    // Method menampilkan seluruh mahasiswa
    public void tampilkanSemua() {
        System.out.println("=== Daftar Mahasiswa di Kelas ===");
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMahasiswa.get(i).info());
        }
        System.out.println("=================================");
    }
}