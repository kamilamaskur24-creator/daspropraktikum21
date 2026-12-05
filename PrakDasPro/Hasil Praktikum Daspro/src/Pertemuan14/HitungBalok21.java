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

    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);
        int p , l , t , L , vol;
        System.out.println("Masukkan panjang ");
        p = nuha.nextInt();

        System.out.println("Masukkan lebar ");
        l = nuha.nextInt();

        System.out.println("Masukkan tinggi ");
        t = nuha.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);

        vol = hitungVolume(p, l , t);
        System.out.println("Volume balok adalah " + vol);

        nuha.close();
    }
    
}
