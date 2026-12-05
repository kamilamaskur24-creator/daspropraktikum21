package Pertemuan14;

public  class daftarPengunjung21{

    static void daftarPengunjung(String...namaPengunjung){
        for (int i= 0; i < namaPengunjung.length; i++) {
            System.out.println(" " + namaPengunjung[i]);
        }
    }
    public static void main(String[] args) {
        daftarPengunjung("Ali" , "Budi" , "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni" , "Eti" , "Fahmi" , "Galih");
    }
}
