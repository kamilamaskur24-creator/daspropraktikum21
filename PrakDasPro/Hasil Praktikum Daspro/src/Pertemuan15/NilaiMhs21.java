package Pertemuan15;

import java.util.Scanner;

public class NilaiMhs21 {
//funsi menghitung nilai akhir mahasiswa
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
//menghitung nilai akhir berdasarkan bobot setiap nilai
    double NA = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) +(0.20 * rataTugas);
//Mengembalikan nilai akhir
        return NA;
    }
//fungsi untuk menentukan status kelulusan
    static String tentukanStatus(double NA) {
//mahasiswa lulus jika nilai akhir lebih dari 50
        if (NA > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
    public static void main(String[] args) {
    Scanner nuha = new Scanner(System.in);
//variabel untuk menghitung jumlah mahasiswa
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

//Variabel untuk mengulang input mahasiswa
    String tambah;
     do {
        System.out.println("INPUT DATA MAHASISWA ");
//input nama mahasiswa
        System.out.print("Nama mahasiswa: ");
        String nama = nuha.nextLine();
//input nilai kuis
        System.out.print("Nilai Kuis: ");
        double kuis = nuha.nextDouble();

//validasi nilai kuis
    while (kuis < 0 || kuis > 100) {
        System.out.println("Nilai tidak valid, masukkan 0-100!");
        System.out.print("Nilai Kuis: ");
        kuis = nuha.nextDouble();
        }

//input nilai UTS
    System.out.print("Nilai UTS: ");
    double uts = nuha.nextDouble();

//validasi nilai UTS
    while (uts < 0 || uts > 100) {
        System.out.println("Nilai tidak valid, masukkan 0-100!");
        System.out.print("Nilai UTS: ");
        uts = nuha.nextDouble();
        }

//input nilai UAS
    System.out.print("Nilai UAS: ");
    double uas = nuha.nextDouble();

//validasi nilai UAS
    while (uas < 0 || uas > 100) {
        System.out.println("Nilai tidak valid, masukkan 0-100!");
        System.out.print("Nilai UAS: ");
        uas = nuha.nextDouble();
    }

//array untuk menyimpan 5 nilai tugas
    double[] tugas = new double[5];
    double totalTugas = 0;
//input 5 nilai tugas
    for (int i = 0; i < tugas.length; i++) {
        System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
        tugas[i] = nuha.nextDouble();

//validasi nilai tugas
    while (tugas[i] < 0 || tugas[i] > 100) {
        System.out.println("Nilai tidak valid, masukkan 0-100!");
        System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
        tugas[i] = nuha.nextDouble();
        }
//menjumlahkan seluruh nilai tugas
        totalTugas += tugas[i];
        }
//menghitung rata-rata tugas
            double rataTugas = totalTugas / tugas.length;
//memanggil function hitungNilaiAkhir
            double NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
//memanggil function tentukanStatus
            String status = tentukanStatus(NA);
//menambahkan jumlah mahasiswa
            jumlahMhs++;
//menghitung jumlah mahasiswa berdasarkan status
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
//menampilkan hasil mahasiswa
            System.out.println("Hasil Nilai Mmahasiswa");
            System.out.println("Nama          : " + nama);
            System.out.println("Rata-rata tugas: " + rataTugas);
            System.out.println("Nilai akhir   : " + NA);
            System.out.println("Status        : " + status);

//membersihkan enter setelah nextDouble()
        nuha.nextLine();
//menanyakan apakah ingin menambah mahasiswa
        System.out.print("\nTambah mahasiswa? (y/t): ");
        tambah = nuha.nextLine();
        // equalsIgnoreCase membandingkan String tanpa membedakan huruf
        } while (tambah.equalsIgnoreCase("y"));

        //Menampilkan rekap seluruh mahasiswa
        System.out.println("Rekap akhir ");
        System.out.println("Jumlah mahasiswa     : " + jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus   : " + jumlahTidakLulus);

        nuha.close();
    }
}
