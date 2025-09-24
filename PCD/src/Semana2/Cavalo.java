package Semana2;

import javax.swing.*;
import java.util.Random;

public class Cavalo extends Thread {

    private int voltas = 30;
    private JTextField txtVoltas;
    private int n;

    public Cavalo(int n, JTextField txtVoltas) {
        this.n = n;
        this.txtVoltas = txtVoltas;
    }

    public void run() {
        try {
            while (voltas > 0) {
                voltas--;
                Random rand = new Random();
                int randomNum = rand.nextInt((100 + 1));
                txtVoltas.setText(voltas + "");
                Thread.sleep(randomNum);
            }
            System.out.println("Cavalo nº" + n + " acabou a corrida");
        } catch (InterruptedException e) {}
    }
}
