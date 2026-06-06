package bagian1.array;

import java.util.Arrays;

public class LatihanMandiri {
    public static void main(String[] args) {
        double[]suhu={30,35,36,37.5,37};
        
        //mengurutkan data array dari yang terendah
        Arrays.sort(suhu);
        
        //- Angka terendah otomatis pindah ke indeks pertama ([0])
        double SuhuTerendah=suhu[0];
        // - Angka tertinggi otomatis pindah ke indeks terakhir ([panjang array - 1])
        double SuhuTertinggi = suhu[suhu.length - 1];
        
        
        
        System.out.println("==tampilkan suhu==");
        System.out.println("suhu terendah harian ="+SuhuTerendah);
        System.out.println("suhu tertinggi harian ="+SuhuTertinggi);
        
        
        String[]NamaHari={"senin","selasa","rabu","kamis","jumat","sabtu","minggu"};
        
        for (int i=0; i <NamaHari.length;i++) {
            if(NamaHari[i].length()>5){
                System.out.println("-" +NamaHari[i]+"( " + NamaHari[i].length()+"huruf )");
            }
        }
        
        int[]angka={4,8,15,16,23,42};
        
       int JumlahAngkaGenap=0;
        for (int i = 0; i < angka.length; i++) {
            if(angka[i]%2==0){
                JumlahAngkaGenap++;
            }
        }
        
                System.out.println("Banyak angka genap di dalamnya adalah: "+ JumlahAngkaGenap +" dari "+angka.length +" total data/angka");        
    }
}