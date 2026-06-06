
package bagian1.array;

public class Latihan2 {
    public static void main(String[] args) {
        int[] nilai={80,75,90,60,85,70};
        
        //for biasa : memiliki akses ke index
        System.out.println("===mengunakkan for===");
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("indeks "+ i +"=" + nilai[i]);
            
        }
        
        //for each lebih ringkas tanpa index
        System.out.println("===menggunakkan for each===");
        int total=0; //penjumlahan semua nilai sesuai data apabila ada data array yang betambha otomatis berubah
        for (int n : nilai) {
           total +=n;
        }
        double rata=(double)total/nilai.length;
        System.out.println("total :"+total);
        System.out.println("rata-rata" + rata);
    }
    
}