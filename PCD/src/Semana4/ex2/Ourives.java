package Semana4.ex2;

public class Ourives extends Thread {

    private Balanca balanca;

    public Ourives(Balanca balanca) {
        this.balanca = balanca;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().toString() + "- inicio do run Ourives");
        while (true) {
            try {
                System.out.println(Thread.currentThread().toString() + " - vai tentar obter 12.5kg de ouro.");
                balanca.get();
                Thread.sleep(3000);
                balanca.setNum();
                System.out.println(Thread.currentThread().toString() + " - lingote nº " + balanca.getNum() + " criado.");
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().toString() + " - antes de tratar InterruptedException.");
                break;
            }
        }
        System.out.println(Thread.currentThread().toString() + " - total de lingotes criados: " + balanca.getNum());
        System.out.println(Thread.currentThread().toString() + "- fim do run Ourives");
    }
}
