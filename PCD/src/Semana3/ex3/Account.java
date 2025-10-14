package Semana3.ex3;

public class Account {

    private double balance;

    public Account() {
        this.balance = 0;
    }

    public synchronized void deposit(double amount) {
        this.balance += amount;
    }

    public double getBalance() {
        return this.balance;
    }

}
