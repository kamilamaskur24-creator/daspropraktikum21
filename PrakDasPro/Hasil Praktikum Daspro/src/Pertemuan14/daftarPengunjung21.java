package Pertemuan14;

public  class daftarPengunjung21{

    public static void daftarPengunjung( int nomorMeja, String ...namaPengunjung){
        for (int i= 0; i < namaPengunjung.length; i++) {
            System.out.println(" " + namaPengunjung[i]);
        }
    }
    //fungsi yang mengembalikan jumlah seluruh harga yang dikirimkan.
    public static int hitungTotalBelanja(int...harga){
        int totalHarga =0;
        for (int nilai: harga) {
            totalHarga += nilai;
        }
        return totalHarga;
    }
    public static void main(String[] args) {
    daftarPengunjung(1, "Ali" , "Budi " , "Citra");

    System.out.println("Total 1 harga: " +  hitungTotalBelanja(5000));
    System.out.println("Total 3 harga: " +  hitungTotalBelanja(5000, 7000, 8000));
    System.out.println("Total 5 harga: " +  hitungTotalBelanja(1000 , 2000 , 3000 , 4000 , 5000));
    }
}
