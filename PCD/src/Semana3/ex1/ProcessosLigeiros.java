package Semana3.ex1;

public class ProcessosLigeiros extends Thread {

    private ContadorC contador;

    public ProcessosLigeiros(ContadorC contador) {
        this.contador = contador;
    }

    public void run() { //synchronized no run() bloqueia todo o trabalho da thread, eliminando o paralelismo
        for (int i = 0; i < 1000; i++) {
            contador.increment();
        }
    }

    public static void main(String[] args) {
        ContadorC contador = new ContadorC();
        ProcessosLigeiros p1 = new ProcessosLigeiros(contador);
        ProcessosLigeiros p2 = new ProcessosLigeiros(contador);
        ProcessosLigeiros p3 = new ProcessosLigeiros(contador);
        ProcessosLigeiros p4 = new ProcessosLigeiros(contador);
        p1.start();
        p2.start();
        p3.start();
        p4.start();
        try {
            p1.join();
            p2.join();
            p3.join();
            p4.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(contador.getCount());

    }


}
