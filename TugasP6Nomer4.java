/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP6;

import java.util.Scanner;

public class TugasP6Nomer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = sc.nextInt();
        String[] nama = new String[n];
        int[] nilai = new int[n];
        String[] status = new String[n];


        for (int i = 0; i < n; i++) {
            System.out.print("Mahasiswa ke-" + (i+1) + ": ");
            System.out.print("\nNama: ");
            nama[i] = sc.next();
            System.out.print("Nilai: ");
            nilai[i] = sc.nextInt();
            if (nilai[i] <= 50) {
                status[i] = "Tidak Lulus";
            } else {
                status[i] = "Lulus";
            }
        }
        System.out.println("\nNo\tNama\t\tNilai\tStatus");

        for (int i = 0; i < n; i++) {
            System.out.println(i+1 + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status[i]);
        }
    }
}
