package bagian2.arraylist;

import java.util.ArrayList;

public class Latihan4 {
    public static void main(String[] args) {
        ArrayList<String> buah=new ArrayList<>();
        buah.add("apel");
        buah.add("mangga");
        buah.add("jeruk");
        buah.add("nanas");
        System.out.println("awal "+buah);
        
        //sisipkan index
        buah.add(1,"pisang");
        System.out.println("sisipkan "+buah);
        
        
        buah.set(0,"anggur");
        System.out.println("ganti "+buah);
        
        buah.remove("nanas");
        System.out.println("hapus"+buah);
      
        System.out.println("ada apel?: " +buah.contains("apel"));//mecocokan data dengan tipe data boolean
        System.out.println("ada anggur?: " +buah.contains("anggur"));//mecocokan data dengan tipe data boolean
        System.out.println("jumlah :"+buah.size());
    }
}