package Pertemuan14;

import java.util.Scanner;

public class Kafe21 {
    //Tambahkan parameter jamKunjung (int) pada fungsi Menu(). 
    public static void Menu(String namaPelanggan , boolean isMember , int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian !");
        } 
        //Jika jamKunjung bernilai 14 sampai 16, tampilkan pesan "Happy Hour! Diskon 20% untuk semua minuman".
        if (jamKunjung >=14 && jamKunjung <=16 ) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp  12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng -  Rp 18,000");
        System.out.println("============================");
        System.out.println("Silahkan pilih Menu yang Anda inginkan ");
    }
//fungsi yang mengembalikan nilai total harga dan parameter masukan pilihan Menu dan banyak pesanan
    public static int hitungTotalHarga21(int pilihMenu, int banyakItem){
        int[] hargaItems = {15000 , 20000 , 22000 , 12000 , 10000 , 18000};
        return hargaItems [pilihMenu - 1] * banyakItem;
    }
    public static double hitungDiskon(int total, String kodePromo, boolean isMember){
//Jika kodePromo adalah "DISKON50", diskonnya 50%. 
//Jika "DISKON30", diskonnya 30%. Selain itu, tampilkan "Kode promo invalid" dan tidak ada diskon dari kode promo.
    double diskon = 0;
    if (kodePromo.equalsIgnoreCase("DISKON50")) {
        diskon += total * 0.50;
    } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
        diskon += total * 0.30;
    } else {
        System.out.println("Kode promo invalid");
    }
    if (isMember) {
        diskon += total * 0.10;
    }
    return diskon;}

    
    //=============fungsi MAIN===============
    public static void main(String[] args) {
        Scanner nuha  = new Scanner(System.in);
//Ubah fungsi main agar nama pelanggan, status member (y/n), dan jam kunjung dibaca dari keyboard menggunakan Scanner,
        System.out.print("Siapa nama anda ? = ");
        String nama = nuha.nextLine();

        System.out.print("Apakah " + nama + " memiliki member ? = ");
        String status = nuha.nextLine();
        boolean isMember = status.equalsIgnoreCase("y");

        System.out.print("Jam berapa " + nama + " berkunjung ? = ");
        int Kunjung = nuha.nextInt();

     //lalu dikirim sebagai argumen ke Menu().
        Menu (nama, isMember, Kunjung);

    //pengguna dapat memesan lebih dari satu jenis menu (misalnya menu 1 dan 3 sekaligus) dan program menampilkan total keseluruhan pesanan;
        int hargaTotal = 0;
        int nomor = 1;

         while (true) {
         System.out.print("pesanan ke-" + nomor + "= menu no. " );
            int pilihMenu= nuha.nextInt();

             if (pilihMenu==0) {
                break; 
            }
            if (pilihMenu <1 ||  pilihMenu >6 ) { 
                System.out.println("menu tidak tersedia ");
                continue;
            }
            System.out.print("Jumlah item ? = ");
            int banyakItem= nuha.nextInt();

            if (banyakItem<=0) {
                System.out.println("harus lebih dari nol");
            continue;
            } 
            int harga = hitungTotalHarga21(pilihMenu, banyakItem);
            hargaTotal+= harga;
            System.out.println("Total Harga pesanan ini: Rp " + harga);
            nomor++;
        } 
        nuha.nextLine();
        System.out.print("Masukkan kode promo(DISKON50 / DISKON30) = ");
        String kodePromo = nuha.nextLine();
           
            
         
        double diskon = hitungDiskon(hargaTotal, kodePromo, isMember);
        double harusDibayar = hargaTotal - diskon;

        System.out.println("Total harga untuk pesanan anda : Rp " + hargaTotal);
        System.out.println("Menggunakan diskon sebesar = "+diskon);
        System.out.println("Yang Harus di bayar: Rp " + harusDibayar);
        }
         }
        
    




