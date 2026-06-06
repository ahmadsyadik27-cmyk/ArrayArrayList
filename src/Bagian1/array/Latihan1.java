
package bagian1.array;
public class Latihan1 {
    public static void main(String[] args) {
      //cara1: deklarasi lalu isi index 1 per 1
      int[]nilai=new int[5];
      nilai[0]=80;
      nilai[1]=75;
      nilai[2]=90;
      nilai[3]=60;
      nilai[4]=85;
      
      
      //cara2 langsung isi saat di buat
      String[]nama={"andi","budi","citra","rifky"};
      
        System.out.println("Nilai pertama :"+nilai[0]);
        System.out.println("Nilai ketiga :"+nilai[2]);
        System.out.println("Nilai lima :" +nilai[4]);
        System.out.println("mahasiswa ke2 :" + nama[1]);
        System.out.println("mahasiswa ke4 :" + nama[3]);
        System.out.println("jumlah nilai:"+ nilai.length);
      
    }
}