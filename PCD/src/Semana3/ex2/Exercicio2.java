package Semana3.ex2;

import java.util.Random;

public class Exercicio2 extends Thread {

    private Fila fila;
    private int tam;
    private Random rand = new Random();

    public Exercicio2(Fila fila, int tam) {
        this.fila = fila;
        this.tam = tam;
    }

    @Override
    public void run() {
        for (int i = 0; i < tam; i++) {
            int valor = rand.nextInt(9) + 1; // valores 1 a 9
            try {
                fila.offer(valor);
                System.out.println(Thread.currentThread().getName() + " adicionou: " + valor);
            } catch (IllegalStateException e) {
                System.out.println(Thread.currentThread().getName() + " não conseguiu adicionar, fila cheia");
            }
        }
    }

    public static void main(String[] args) {
        Fila f = new Fila(30);

        // Criar 6 threads
        Exercicio2[] threads = new Exercicio2[3];
        for (int i = 0; i < 3; i++) {
            threads[i] = new Exercicio2(f, 15);
            threads[i].setName("Thread-" + (i + 1));
            threads[i].start();
        }

        // Esperar todas terminarem
        for (int i = 0; i < 3; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Mostrar fila final
        System.out.println("\nFila final:");
        System.out.println(f);

        //isso causa sobrescrita de elementos, perda de dados ou contagem errada.
        //
        //Por isso, às vezes você vê 15 elementos (uma thread conseguiu adicionar tudo, as outras foram bloqueadas ou sobrescreveram)
        //
        //Às vezes você vê 30 elementos (as threads adicionaram sem conflito nesse ciclo específico).

        // Consumir fila
        int count = 0;
        boolean zeroEncontrado = false;
        while (!f.empty()) {
            int valor = f.poll();
            if (valor == 0) zeroEncontrado = true;
            count++;
        }

        System.out.println("\nElementos lidos: " + count);
        System.out.println("Zero encontrado? " + zeroEncontrado);
    }
}
