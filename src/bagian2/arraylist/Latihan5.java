package bagian2.arraylist;

import java.util.ArrayList;

public class Latihan5 {
    public static void main(String[] args) {
        ArrayList<Integer>nilai=new ArrayList<>();
        nilai.add(80);
        nilai.add(75);
        nilai.add(90);
        
        int total =0;
        for (int n :nilai) {
            total +=n;
        }
        double rataRata=(double)total/nilai.size();
        
        System.out.println("data "+nilai);
        System.out.println("total "+total);
        System.out.println("rata rata "+rataRata);
    }
  
}