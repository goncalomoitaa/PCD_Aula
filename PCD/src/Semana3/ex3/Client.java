package Semana3.ex3;

import java.util.Random;

public class Client extends Thread {

    private Account account;
    private double totalAmount;
    private String name;

    public Client(Account account, String name) {
        this.account = account;
        this.name = name;
        totalAmount = 0;
    }

    public void run() {
        while(!interrupted()) {
            double deposit = Math.random() * 100.000000001;
            account.deposit(deposit);
            totalAmount += deposit;
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                break;
            }
            System.out.println(name + " deposit: " + deposit);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();
        Client[] threads = new Client[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Client(account, "Thread " + i);
            threads[i].start();
        }
        Thread.sleep(10000);
        for (int i = 0; i < 10; i++) {
            threads[i].interrupt();
        }
        // Esperar todas terminarem
        for (int i = 0; i < 10; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        double totalAmount = 0;
        for (int i = 0; i < 10; i++) {
            totalAmount += threads[i].totalAmount;
        }
        System.out.println("Saldo total: " + account.getBalance());
        System.out.println("Total: " + totalAmount);

    }
}
