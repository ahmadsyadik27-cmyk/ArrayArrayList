package bagian2.arraylist;

import java.util.ArrayList;

public class Latihan3 {
    public static void main(String[] args) {   
    // Membuat ArrayList kosong yang menampung String
    ArrayList<String> mahasiswa = new ArrayList<>();
    // add() menambah elemen di akhir
    mahasiswa.add("Andi");
    mahasiswa.add("Budi");
    mahasiswa.add("Citra");
    mahasiswa.add("rifky");
    System.out.println("Isi list : " + mahasiswa);
    System.out.println("Jumlah : " + mahasiswa.size());
    System.out.println("Index 1 : " + mahasiswa.get(1)); 
    System.out.println("Index 4 : " + mahasiswa.get(3)); 
    }
}

//add(elemen) Menambah elemen di posisi terakhir.
//add(i, elemen) Menyisipkan elemen pada indeks i.
//get(i) Mengambil elemen pada indeks i.
//set(i, elemen) Mengganti elemen pada indeks i.
//remove(i) Menghapus elemen pada indeks i.
//remove("X") Menghapus objek pertama yang bernilai "X".
//size() Mengembalikan jumlah elemen.
//contains(x) Mengecek apakah x ada (true atau false).
//isEmpty() Mengecek apakah list kosong (true atau false).
//clear() Mengosongkan seluruh list.