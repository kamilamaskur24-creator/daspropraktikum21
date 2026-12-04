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
    public static int hitungTotalHargaNoAbsen(int pilihMenu, int banyakItem){
        int[] hargaItems = {15000 , 20000 , 22000 , 12000 , 10000 , 18000};
        if (pilihMenu <1 ||  pilihMenu >6 || banyakItem <=0) {
        }
        int hargaTotal = hargaItems [pilihMenu - 1] * banyakItem;
        return hargaTotal;
    }
    //fungsi MAIN
    public static void main(String[] args) {
        Scanner nuha  = new Scanner(System.in);
//Ubah fungsi main agar nama pelanggan, status member (y/n), dan jam kunjung dibaca dari keyboard menggunakan Scanner,
        System.out.print("Siapa nama anda ? = ");
        String nama = nuha.nextLine();

        System.out.print("Apakah " + nama + " memiliki member ? = ");
        String status = nuha.nextLine();
        boolean member = status.equalsIgnoreCase("y");

        System.out.print("Jam berapa " + nama + " berkunjung ? = ");
        int Kunjung = nuha.nextInt();

     //lalu dikirim sebagai argumen ke Menu().
        Menu (nama, member , Kunjung);

//Modifikasi fungsi main di dalam class tersebut, dan eksekusi fungsi Menu() dari dalam fungsi main untuk menampilkan daftar menu kafe
        System.out.print("Masukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = nuha.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = nuha.nextInt();

        int totalBayar = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan anda : Rp " + totalBayar);
        }
    }

