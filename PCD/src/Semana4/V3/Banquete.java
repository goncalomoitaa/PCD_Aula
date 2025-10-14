package Semana4.V3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Banquete {

    private final LinkedList<Javali> javalis = new LinkedList<>(); //é final de modo a garantir que só exista uma única mesa

    public synchronized void put(Javali javali) throws InterruptedException {
        while(javalis.size() > 1) {
            wait();
        }
        this.javalis.add(javali);
        notify();
    }

    public synchronized Javali get() throws InterruptedException {
        while (javalis.isEmpty()) {
            wait();
        }
        try {
            return javalis.removeFirst();
        } finally {
            notify(); //depois de um gauleis retirar um javali os cozinheiros são notificados que podem adicionar mais caso seja possivel
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Banquete mesa1 = new Banquete();
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            threads.add(new Cozinheiro(mesa1, "Walter - " + i));
        }

        for (int i = 0; i < 2; i++) {
            threads.add(new Gauleis(mesa1, "Jesse - " + i));
        }

        //caso por exemplo um gaules coma uma javali, a mesa vai ficar vazia e ele vai fazer notify()
        //caso acorde outro gaules como está vazia vai ficar em wait() e não vai acordar nenhuma thread, havendo assim deadlock

        threads.forEach(Thread::start);

        threads.forEach(t -> {
            try {
                t.join();
            } catch (InterruptedException e) {
            }
        });
        System.out.println("Sem bloqueio");
    }

}
