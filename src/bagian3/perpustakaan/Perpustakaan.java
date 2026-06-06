package bagian3.perpustakaan;

import java.util.ArrayList;

public class Perpustakaan {
    // ArrayList yang menampung objek bertipe Buku
    private ArrayList<Buku> koleksi = new ArrayList<>();
// Menambah satu buku ke koleksi
public void tambahBuku(Buku buku) {
koleksi.add(buku);
}
// Menampilkan seluruh koleksi beserta nomor urut
public void tampilkanKoleksi() {
System.out.println("== Koleksi Perpustakaan ==");
for (int i = 0; i < koleksi.size(); i++) {
Buku b = koleksi.get(i);
System.out.println((i + 1) + ". " + b.info());
}
}
// Mencari buku berdasarkan judul, lalu menandainya dipinjam
public void pinjamBuku(String judul) {
for (Buku b : koleksi) {
if (b.getJudul().equals(judul)) {
if (b.isDipinjam()) {
System.out.println(judul + " sedang dipinjam.");
} else {
b.setDipinjam(true);
System.out.println(judul + " berhasil dipinjam.");
}
return;
}
}
System.out.println("Buku " + judul + " tidak ditemukan.");
}
// Menghitung jumlah buku yang masih tersedia
public int jumlahTersedia() {
int jumlah = 0;
for (Buku b : koleksi) {
if (!b.isDipinjam()) {
jumlah++;
}
}
return jumlah;

}

public void kembalikanBuku(String judul){
    for (Buku b : koleksi) {
        // Mencari buku yang judulnya cocok
        if (b.getJudul().equalsIgnoreCase(judul)) {
            if (!b.isDipinjam()) {
                // Jika statusnya memang tidak sedang dipinjam
                System.out.println("Buku '" + judul + "' sebenarnya tidak sedang dipinjam.");
            } else {
                // Mengubah status menjadi false (tersedia kembali)
                b.setDipinjam(false);
                System.out.println("Buku '" + judul + "' berhasil dikembalikan.");
            }
            return; // Keluar dari method karena buku sudah ditemukan
        }
    }
    // Jika perulangan selesai dan tidak ada judul yang cocok
    System.out.println("Buku '" + judul + "' tidak ditemukan di perpustakaan.");
}
public void cariPenulis(String penulis) {
        System.out.println("== Hasil Pencarian Penulis: '" + penulis + "' ==");
        boolean ditemukan = false;
        int nomor = 1;

        for (Buku b : koleksi) {
            if (b.getPenulis().equalsIgnoreCase(penulis)) {
                System.out.println(nomor + ". " + b.info());
                nomor++;
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada buku yang ditemukan dari penulis " + penulis);
        }
}
}