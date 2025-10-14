package Semana4.V2;

import java.util.LinkedList;
import java.util.List;

public class Banquete {

    private final LinkedList<Javali> javalis = new LinkedList<>(); //é final de modo a garantir que só exista uma única mesa

    public synchronized void put(Javali javali) throws InterruptedException {
        while(javalis.size() >= 10) {
            wait();
        }
        this.javalis.add(javali);
        notifyAll();
    }

    public synchronized Javali get() throws InterruptedException {
        while (javalis.isEmpty()) {
            wait();
        }
        try {
            return javalis.removeFirst();
        } finally {
            notifyAll(); //depois de um gauleis retirar um javali os cozinheiros são notificados que podem adicionar mais caso seja possivel
        }
    }

    public static void main(String[] args) {
        Banquete mesa1 = new Banquete();
        //List<versao1.Cozinheiro> cozinheiros = IntStream.range(0, 5)
        //      .mapToObj(i -> new versao1.Cozinheiro(mesa, "Walter - " + i)).toList();
        List<Cozinheiro> cozinheiro1s = new LinkedList<>();
        for (int i = 0; i < 5; i++) {
            cozinheiro1s.add(new Cozinheiro(mesa1, "Walter - " + i));
        }

        List<Gauleis> gaulese = new LinkedList<>();
        for (int i = 0; i < 10; i++) {
            gaulese.add(new Gauleis(mesa1, "Jesse - " + i));
        }

        cozinheiro1s.forEach(Thread::start);
        gaulese.forEach(t -> t.start());
    }

}
