package Pertemuan14;

import java.util.Scanner;

public class RekapLoundry21 {
    static Scanner nuha = new Scanner(System.in);

//Fungsi untuk menginputkan data berat cucian setiap layanan untuk setiap hari.
    static String[] layanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };
    static int[] harga = {6000, 8000, 5000, 12000};

    static String[] hari = {
        "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
    };
    static int[][] inputData() {
        int[][] data = new int[4][6];

        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);

            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat hari " + hari[j] + ": ");
                data[i][j] = nuha.nextInt();
            }
        }
        return data;
    }

    //Fungsi untuk menampilkan seluruh data dalam bentuk tabel.
    static void tampilData(int[][] data) {
        System.out.println("TABEL REKAP LAUNDRY");
        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%10s", hari[j]);
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%10d", data[i][j]);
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

        for (int i = 1; i < layanan.length; i++) {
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
        int totalTerbesar = 0;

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

        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + " : Rp" + pendapatan);
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);
        int[][] data = inputData();
        tampilData(data);
        System.out.println(" Total Berat Per layanan");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak(data);
        int indeksHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[indeksHari]);
        pendapatan(data);
        nuha.close();
    }
}
