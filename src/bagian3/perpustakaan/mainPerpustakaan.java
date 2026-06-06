
package bagian3.perpustakaan;
public class mainPerpustakaan {
    public static void main(String[] args) {
        // Membuat objek pengelola
        Perpustakaan perpus = new Perpustakaan();
        // Membuat objek Buku lalu memasukkannya ke koleksi
       perpus.tambahBuku(new Buku("Laskar Pelangi", "Andrea Hirata", 2005));
        perpus.tambahBuku(new Buku("Bumi Manusia", "Pramoedya", 1980));
        perpus.tambahBuku(new Buku("Negeri 5 Menara", "Ahmad Fuadi", 2009));
        perpus.tambahBuku(new Buku("Anak Semua Bangsa", "Pramoedya", 1981));
        perpus.tampilkanKoleksi();
        System.out.println();
        perpus.pinjamBuku("Bumi Manusia");
        perpus.pinjamBuku("Bumi Manusia"); // coba pinjam kedua kali
        System.out.println();
        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia: " + perpus.jumlahTersedia());
        
        System.out.println("=== Uji Coba Pengembalian Buku ===");
        
        // 1. Coba kembalikan buku yang sedang dipinjam
        perpus.kembalikanBuku("Bumi Manusia"); 
        
        // 2. Coba kembalikan lagi untuk melihat validasi statusnya
        perpus.kembalikanBuku("Bumi Manusia"); 
        
        // 3. Coba kembalikan buku yang tidak ada di list
        perpus.kembalikanBuku("Harry Potter"); 
        System.out.println();
        
        // Tampilkan koleksi akhir untuk memastikan status berubah menjadi [Tersedia]
        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia sekarang: " + perpus.jumlahTersedia());
        
        perpus.cariPenulis("Pramoedya");
        System.out.println();
        
        // Coba cari penulis yang tidak terdaftar
        perpus.cariPenulis("Tere Liye");
    }
}