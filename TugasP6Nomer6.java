/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP6;

import java.util.*;

public class TugasP6Nomer6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Masukkan berapa banyak angka: ");
        int n = sc.nextInt();

        try {
            for (int i = 0; i < n; i++) {
                System.out.print("Angka ke-" + i + ": ");
                list.add(sc.nextInt());
            }

            int sum = 0;
            for (int x : list) sum += x;
            System.out.println("Rata-rata: " + (double) sum / n);

        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus angka!");
        }
    }
}
