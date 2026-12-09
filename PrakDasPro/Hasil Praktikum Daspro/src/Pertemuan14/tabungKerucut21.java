package Pertemuan14;

import java.util.Scanner;

public class tabungKerucut21 {
    static double luasLingkaran(double r) {
        return 3.14 * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung(double r, double t) {
        return 2 * 3.14 * r * (r + t);
    }
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }
    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);

        int kerucut;
        double r, t;
        do {
            System.out.println("TABUNG DAN KERUCUT ");
            System.out.println("1  - 4: input kerucut untuk jari jari  ");
            System.out.println("selain itu masukkan tinggi ");
            kerucut = nuha.nextInt();

            if (kerucut >= 1 && kerucut <= 4) {
                System.out.print("Masukkan jari-jari: ");
                r = nuha.nextDouble();
                if (kerucut != 1) {
                    System.out.print("Masukkan tinggi: ");
                    t = nuha.nextDouble();
                } else {
                    t = 0;
                }
                switch (kerucut) {
                    case 1:
                        System.out.println("Luas Lingkaran = " + luasLingkaran(r));
                        break;
                    case 2:
                        System.out.println("Volume Tabung = " + volumeTabung(r, t));
                        break;
                    case 3:
                        System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r, t));
                        break;
                    case 4:
                        System.out.println("Volume Kerucut = " + volumeKerucut(r, t));
                        break;
                }
            } else if (kerucut != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }
        } while (kerucut != 0);

        System.out.println("Program selesai.");
        nuha.close();
    }
}



    

