package Pertemuan14;

import java.util.Scanner;

public class BankSampah21 {
    static Scanner nuha = new Scanner(System.in);
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = nuha.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println(" DATA SETORAN NASABAH ");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int terbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbesar]) {
                terbesar = i;
            }
        }

        return terbesar;
    }
    public static void main(String[] args) {
        Scanner nuha = new Scanner(System.in);
        System.out.print("Masukkan jumlah nasabah: ");
        int n = nuha.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            nuha.close();
            return;
        }
        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);
        System.out.println("SALDO SETIAP NASABAH ");

        double harga = 3000;
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], harga);

            System.out.println("Nasabah ke-" + (i + 1) +
                    " : Rp" + saldo);
        }
        System.out.println("\nTotal seluruh setoran = "
                + totalSetoran(setoran) + " kg");

        int indeks = nasabahTerbanyak(setoran);

        System.out.println("Setoran terbesar = Nasabah ke-"
                + (indeks + 1));

        System.out.println("Berat setoran terbesar = "
                + setoran[indeks] + " kg");

        nuha.close();
    }
}
