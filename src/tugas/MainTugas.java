package tugas;

public class MainTugas {
    public static void main(String[] args) {
        // Poin 4: Menyimpan daftar mata kuliah dalam array String (ukuran tetap)
        String[] mataKuliah = {"Pemrograman Berorientasi Objek", "Struktur Data", "Basis Data"};
        
        // Menampilkan daftar mata kuliah
        System.out.println("=== DAFTAR MATA KULIAH ===");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        // Poin 3: Membuat objek KelasKuliah
        KelasKuliah kelas = new KelasKuliah();

        // Poin 3: Menambah minimal 5 objek Mahasiswa
        System.out.println("--- Mengisi Data Mahasiswa Awal ---");
        kelas.tambahMahasiswa(new Mahasiswa("Rifky", "2410010072", 85.5));
        kelas.tambahMahasiswa(new Mahasiswa("Arif", "2410010377", 58.0));
        kelas.tambahMahasiswa(new Mahasiswa("Udin", "2410010020", 75.0));
        kelas.tambahMahasiswa(new Mahasiswa("Amat", "2410010034", 45.5));
        kelas.tambahMahasiswa(new Mahasiswa("Agus", "2410010098", 90.0));
        System.out.println();

        // Menampilkan semua data awal
        kelas.tampilkanSemua();
        System.out.println();

        // Poin 5: Menampilkan rata-rata nilai dan jumlah mahasiswa yang lulus
        System.out.println("=== STATISTIK KELAS ===");
        System.out.printf("Rata-rata Nilai Kelas : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus: " + kelas.jumlahLulus() + " orang");
        System.out.println("Total Mahasiswa       : " + kelas.getJumlahMahasiswa() + " orang");
        System.out.println();

        // Poin 6: Menambahkan satu objek Mahasiswa baru ke dalam koleksi
        System.out.println("--- Pendaftaran Mahasiswa Baru ---");
        kelas.tambahMahasiswa(new Mahasiswa("Siti", "2510010089", 65.0));
        System.out.println();

        // Poin 6: Menampilkan kembali jumlah data terbaru beserta list akhirnya
        System.out.println("=== DATA TERBARU ===");
        System.out.println("Jumlah Total Mahasiswa Sekarang: " + kelas.getJumlahMahasiswa() + " orang");
        kelas.tampilkanSemua();
    }
}