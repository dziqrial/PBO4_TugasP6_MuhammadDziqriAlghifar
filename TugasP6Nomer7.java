/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP6;

class HitungTotalThread extends Thread {

    private int[] data;

    // constructor
    public HitungTotalThread(int[] data) {
        this.data = data;
    }

    @Override
    public void run() {
        int total = 0;

        // foreach untuk hitung total
        for (int x : data) {
            total += x;
        }

        System.out.println("Total array = " + total +
                           " (oleh: " + this.getName() + ")");
    }
}

public class TugasP6Nomer7 {
    public static void main(String[] args) {

        int[] arr = {12, 4, 5, 2, 6};

        // buat object thread
        HitungTotalThread t1 = new HitungTotalThread(arr);
        t1.setName("Thread-Pewaris");

        // jalankan thread
        t1.start();
    }
}
