/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP6;

class MultiThread extends Thread {

    public MultiThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Thread aktif: " + this.getName());
    }
}

public class TugasP6Nomer8 {
    public static void main(String[] args) {

        // Membuat banyak thread
        for (int i = 1; i <= 10; i++) {
            MultiThread t = new MultiThread("Thread-" + i);
            t.start();
        }
    }
}