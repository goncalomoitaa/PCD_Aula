package Semana2;

import java.util.Random;

public class NameThread extends Thread {

    private int i;

    public NameThread(int i) {
        this.i = i;
    }

    public void run () {
        try {
            for(int count = 0; count < 10; count++) {
                System.out.println("id : " + i + " count : " + (count + 1)); //imprime o id
                Random rand = new Random();
                int randomNum = rand.nextInt((2 - 1) + 1) + 1; //espera entre 1-2 seg
                Thread.sleep(randomNum * 1000);
            }
        } catch (InterruptedException e) {}
    }

    public static void main ( String args []) throws InterruptedException {
        Thread t = new NameThread(2);
        Thread t2 = new NameThread(3);
        t.start();
        t2.start();
        //Thread . sleep (12000); caso tivesse isto a funcionar o t e t2 executavam enquanto n passar 12 seg
        //t . interrupt ();       pois s thread do tempo é diferente das outras duas e depois dela executar é que passa para a de baixo
//        t.join();
//        t2.join();//o join permite que seja executado as 10 vezes cada um antes de imprimir a mensagem
//        System.out.println("o programa terminou");
        Thread.sleep(4000);
        t.interrupt();
        t2.interrupt();
     }

}
