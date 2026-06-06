package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiri {
    public static void main(String[] args) {
        ArrayList<String> daftarBelanja= new ArrayList<>();
        daftarBelanja.add("mie");
        daftarBelanja.add("telur");
        daftarBelanja.add("minyak");
        daftarBelanja.add("sabun");
        System.out.println("data awal" + daftarBelanja);
        
        daftarBelanja.remove("telur");
        System.out.println("data akhir " + daftarBelanja);
        System.out.println("jumlah data " + daftarBelanja.size());
        
        
        ArrayList<Integer>angka=new ArrayList<>();
        angka.add(1);
        angka.add(5);
        angka.add(3);
        angka.add(7);
        angka.add(10);
        
        int angkaTerbesar=angka.get(0);
        for (int i = 0; i < angka.size(); i++) {
            if(angka.get(i)>angkaTerbesar){
                angkaTerbesar = angka.get(i);
            } 
        }
        System.out.println("Nilai terbesar di dalam ArrayList adalah: " + angkaTerbesar);
        
        ArrayList<String>nama=new ArrayList<>();
        nama.add("rifky");
        nama.add("arif");
        nama.add("udin");
        nama.add("amat");
        nama.add("agus");
        
        System.out.println("Semua Nama: " + nama);
        System.out.println("-----------------------------------");
        System.out.println("Nama yang diawali dengan huruf 'A':");
        
        for (int i = 0; i <nama.size(); i++) {
            String namaA=nama.get(i);
            if(namaA.startsWith("a")|| namaA.startsWith("A")){
                System.out.println("-"+ namaA);
            }
        }
        
        
    }
}