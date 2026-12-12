package Pertemuan15;

import java.util.Scanner;

public class Pegawai21 {
// fungsi untuk mencari jam kerja terbanyak dalam sehari
    public  static int cariJamTerbanyak(int[] jamKerja) {
//menganggap nilai pertama sebagai jam kerja terbesar sementara
        int terbesar = jamKerja[0];
//membandingkan jam kerja setiap hari
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }
//mengembalikan jam kerja paling banyak
        return terbesar;
    }
//fungsi untuk menentukan status lembur pegawai
    public static String tentukanStatusLembur(int totalJam) {
//jika total jam lebih dari 40, pegawai lembur
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);

//input jumlah pegawai
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = nuha.nextInt();
        nuha.nextLine(); //membersihkan enter setelah nextInt()

//array untuk menyimpan nama pegawai
        String[] nama = new String[jumlahPegawai];
//array 2 dimensi untuk menyimpan jam kerja 5 hari
        int[][] jamKerja = new int[jumlahPegawai][5];
//array untuk menyimpan total jam kerja setiap hari
        int[] totalPerHari = new int[5];
//input data setiap pegawai
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = nuha.nextLine();

//Input jam kerja selama 5 hari
            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                int jam = nuha.nextInt();

//validasi jam kerja harus 0 sampai 12
                while (jam < 0 || jam > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jam = nuha.nextInt();
                }
//menyimpan jam kerja ke array 2 dimensi
                jamKerja[i][j] = jam;
//menambahkan jam kerja ke total hari tersebut
                totalPerHari[j] += jam;
            }
            nuha.nextLine(); //membersihkan enter
        }
//menampilkan rekap setiap pegawai
        System.out.println("REKAP JAM KERJA PEGAWAI");

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
//menghitung total jam kerja satu pegawai
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
//memanggil fungsi cariJamTerbanyak
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
//memanggil fugsi tentukanStatusLembur
            String status = tentukanStatusLembur(totalJam);
            System.out.println("Nama pegawai : " + nama[i]);
            System.out.println("Total jam    : " + totalJam);
            System.out.println("Jam terbanyak: " + terbanyak);
            System.out.println("Status       : " + status);
        }
//menampilkan total jam kerja setiap hari
        System.out.println("TOTAL JAM KERJA PER HARI");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j]);
//mencari hari dengan total jam kerja tertinggi
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: Hari ke-" + (hariTertinggi + 1));
        nuha.close();
    }
}

