/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP6;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Acer
 */
public class TugasP6Nomer3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //jawaban poin a
        System.out.print("Masukkan Jumlah Elemen Array: ");
        int jumlah = input.nextInt();
        int[] array = new int[jumlah]; 
        //jawaban poin b
        for (int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan Nilai pada index[" + i + "]: ");
            array[i]= input.nextInt();
        }
        
        //jawaban poin c
        int nilTerbesar = 0;
        int nilTerkecil = 0;
        int indexNilTerbesar = 0;
        int indexNilTerkecil = 0;
        for (int i = 0; i < jumlah; i++) {
            if (array[i]>nilTerbesar) {
                nilTerbesar = array[i];
                indexNilTerbesar = i;
            }
            if (array[i]>nilTerkecil) {
                nilTerkecil = array[i];
                indexNilTerkecil = i;
            }
        }
        System.out.println("nilai terbesar terdapat pada index ke "
                            + indexNilTerbesar + " dengan nilai: "
                            + nilTerbesar );
        System.out.println("nilai terbesar terdapat pada index ke "
                            + indexNilTerkecil + " dengan nilai: "
                            + nilTerkecil );
        
        //jawaban poin d
        int total = 0;
        double rataRata;
        for (int x: array){
            total += x;
        }
        rataRata = (double)total / jumlah;
        
        System.out.println("Total Jumlah: " + total);
        System.out.println("Rata rata Jumlah: " + rataRata);
        
        //jawaban poin e
        int totalJumlahGanjil = 0;
        for (int i = 1; i < jumlah; i+= 2) {
            totalJumlahGanjil += array[i];
        }
        System.out.println("Jumlah elemen berindex ganjil: " + totalJumlahGanjil);
        //jawaban poin f
        int totalJumlahGenap = 0;
        for (int i = 0; i < jumlah; i+= 2) {
            totalJumlahGenap += array[i];
        }
        System.out.println("Jumlah elemen berindex genap: " + totalJumlahGenap);
        
        //jawaban poin g
        int cek = totalJumlahGanjil+totalJumlahGenap;
        if (cek % 2 == 0) {
            System.out.println("Hasil cek: "+ cek + ", nilai Genap");
        } else {
            System.out.println("Hasil cek: "+ cek + ", nilai Ganjil");
        }
        
        //jawaban poin h
        Arrays.sort(array);
        System.out.println("Array setelah diurutkan: " + Arrays.toString(array));
    }
}
