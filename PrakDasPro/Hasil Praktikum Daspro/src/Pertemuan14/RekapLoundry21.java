package Pertemuan14;

import java.util.Scanner;

public class RekapLoundry21 {
    static Scanner nuha = new Scanner(System.in);
//Fungsi untuk menginputkan data berat cucian setiap layanan untuk setiap hari
//Sesuaikan ukuran array dan proses perhitungan agar tetap berjalan dengan benar.
    static String[] layanan;
    static int[] harga;
//Modifikasi program pada 3 (a) sehingga jumlah layanan dan jumlah hari dibaca dari input pengguna. 
    static int[][] inputData(int jumlahLayanan, int jumlahHari) {

        layanan = new String[jumlahLayanan];
        harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

//Untuk setiap layanan, nama layanan 
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = nuha.nextLine();
//harga per kg juga dibaca dari input pengguna,
            System.out.print("Harga per kg: Rp");
            harga[i] = nuha.nextInt();
//sedangkan hari cukup ditampilkan sebagai Hari ke-1, Hari ke-2, dan seterusnya. 
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat Hari ke-" + (j + 1) + ": ");
                data[i][j] = nuha.nextInt();
            }
            nuha.nextLine();
        }
        return data;
    }
//Fungsi untuk menampilkan seluruh data dalam bentuk tabel.
    static void tampilData(int[][] data) {
        System.out.println("TABEL REKAP LAUNDRY");
        System.out.printf("%-18s", "Layanan");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%12d", data[i][j]);
            }
            System.out.println();
        }
    }
//Fungsi totalPerLayanan(int[][] data, int idxLayanan) yang mengembalikan total berat cucian satu layanan selama 6 hari 
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
//Fungsi untuk menampilkan layanan dengan total berat cucian tertinggi (tampilkan nama layanan dan totalnya)
    static void layananTerbanyak(int[][] data) {
        int terbesar = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }
        System.out.println("Layanan dengan berat tertinggi: " + layanan[terbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, terbesar) + " kg");
    }
 //Fungsi hariTersibuk(int[][] data) yang mengembalikan indeks hari dengan total berat cucian terbesar.
    static int hariTersibuk(int[][] data) {
        int terbesar = 0;
        int totalTerbesar = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalTerbesar) {
                totalTerbesar = total;
                terbesar = j;
            }
        }
        return terbesar;
    }
    //Fungsi untuk menghitung dan menampilkan pendapatan setiap layanan serta total pendapatan selama 6 har
    static void pendapatan(int[][] data) {
        double totalPendapatan = 0;
        System.out.println("PENDAPATAN LAUNDRY");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + " : Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = nuha.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = nuha.nextInt();
        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");
            nuha.close();
            return;
        }
        nuha.nextLine();
        int[][] data = inputData(jumlahLayanan, jumlahHari);
        tampilData(data);
        System.out.println("TOTAL BERAT PER LAYANAN");
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak(data);
        int indeksHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (indeksHari + 1));
        pendapatan(data);
        nuha.close();
    }
}
