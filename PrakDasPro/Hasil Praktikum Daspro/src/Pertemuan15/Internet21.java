package Pertemuan15;

import java.util.Scanner;

public class Internet21 {
//fungsi untuk menghitung rata-rata kecepatan internet
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
// untuk menghitung jumlah pengujian yang berhasil
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

//menghitung total kecepatan dari semua pengujian
        for (int i = 0; i < hasilUji.length; i++) {

//nilai 0 berarti pengujian gagal, jadi tidak dihitung
            if (hasilUji[i] != 0) {
                total += hasilUji[i];
            }
        }
//jika semua pengujian gagal, rata-rata bernilai 0
        if (jumlahBerhasil == 0) {
            return 0;
        }
//mengembalikan hasil rata-rata
        return total / jumlahBerhasil;
    }
// fungsi untuk menentukan status kelayakan internet
    public static String tentukanStatus(double rataRata) {
 // >= digunakan untuk membandingkan nilai
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);

//array untuk menyimpan 5 hasil pengujian internet
    double[] hasilUji = new double[5];
    int jumlahGagal = 0;
//input hasil pengujian sebanyak 5 kali
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = nuha.nextDouble();
// == digunakan untuk membandingkan nilai primitif
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
//memanggil fungsi hitungRataRata
    double rataRata = hitungRataRata(hasilUji, jumlahGagal);
//memanggil fungsi tentukanStatus
    String status = tentukanStatus(rataRata);
//menampilkan hasil
    System.out.println("HASIL EVALUASI");
    System.out.println("Jumlah uji gagal : " + jumlahGagal);
    System.out.println("Rata-rata        : " + rataRata + " Mbps");
    System.out.println("Status           : " + status);

    nuha.close();
    }
}