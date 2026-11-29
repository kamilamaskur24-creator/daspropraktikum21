package Pertemuan13;

import java.util.Scanner;

public class TugasMandiri {
    public static void main(String[] args) {
    Scanner nuha = new Scanner(System.in);

    int survei [] [] =  new int [10] [6] ;

    System.out.println("\n Survei mengukur kepuasan pelanggan ");

    //mengisi nilai survei 
    for (int i = 0; i < survei.length; i++) {
        System.out.println("\n Responden ke-" + (i+1));

        for (int j = 0; j < survei[i] .length; j++) {
            System.out.print("Masukkan nilai Pertanyaan ke-" + (j+1)+ "(nilai hanya 1-5) : ");
            survei[i][j] = nuha.nextInt();

            while (survei [i][j] <1 || survei [i] [j] >5) {
                System.out.print("nilai harus 1 - 5, masukkan ulang = ");
                survei[i][j] = nuha.nextInt();
                
            }
        }
    }
    //menghitung rata rata tiap responden
    System.err.println("Rata Rata Setiap Responden");
    for (int i = 0; i < survei.length; i++) {
        int total = 0;

        for (int j = 0; j < survei[i].length; j++) {
            total += survei[i][j];
        }
        //pembagi rata rata responden
        double rataRataResponden = (double) total / survei[i].length;
        System.out.println("Responden ke " + (i+1) + ": " + rataRataResponden);
    }
    
    //rata rata tiap pertanyaan
    System.out.println("Rata Rata Setiap Pertanyaan");
    for (int j = 0; j < survei[0].length; j++) {
        int total2 = 0;
        for (int i = 0; i < survei.length; i++) {
            total2 += survei[i][j];
        }

        //pembagi rata rata pertanyaan;
        double rataRataPertanyaan = (double) total2 / survei.length;
        System.out.println("Pertanyaan ke " + (j+1)+ ":" + rataRataPertanyaan);

        }

        //rata rata semuanya
        int totalSemuanya = 0;
        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {
                totalSemuanya+= survei[i][j];
            }
        }
        //pembagi rata rata semuanya
        double rataRataSemuanya = (double) totalSemuanya /(survei.length * survei[0].length) ;

        System.out.println("Rata Rata Seluruh survei = " + rataRataSemuanya);

        nuha.close();
    }

    }

