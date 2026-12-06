package Pertemuan14;

import java.util.Scanner;

public class HitungBalok21 {
    static int hitungLuas(int pjg , int lb){
        int Luas = pjg * lb;
        return  Luas;
    }
    static int hitungVolume (int tinggi , int a , int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int  hitungLuasPermukaanBalok (int p , int l , int t){
        return 2 * hitungLuas(p, l ) + 2 * hitungLuas(p, t) + 2 * hitungLuas(l , t);
    }

    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke " + i + " = ");
            
        int p, l, t;

        System.out.println("Masukkan panjang ");
        p = nuha.nextInt();

        System.out.println("Masukkan lebar ");
        l = nuha.nextInt();

        System.out.println("Masukkan tinggi ");
        t = nuha.nextInt();

        int L = hitungLuasPermukaanBalok(p, l, t);
        int volume = hitungVolume(t, p, l);
        

        System.out.println("Luas permukaan balok: " + L);
        System.out.println("Volume balok: " + volume);

    }
        nuha.close();
    }
    
}
