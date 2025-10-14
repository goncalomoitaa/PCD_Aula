package Semana4.ex2;

public class Escavadora extends Thread {

    private Balanca balanca;

    public Escavadora(Balanca balanca) {
        this.balanca = balanca;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().toString() + "- inicio do run Escavadora.");
        while (true) {
            try {
                double valor = Math.random();
                System.out.println(Thread.currentThread().toString() + " - vai colocar ouro na balança.");
                balanca.put(valor);
                System.out.println(Thread.currentThread().toString() + " - antes de dormir.");
                Thread.sleep(500);
                System.out.println(Thread.currentThread().toString() + " - depois de dormir.");
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().toString() + " - antes de tratar InterruptedException.");
                break;
            }
        }
        System.out.println(Thread.currentThread().toString() + "- fim do run Escavadora.");
    }

}
