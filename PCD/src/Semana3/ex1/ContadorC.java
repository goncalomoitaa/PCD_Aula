package Semana3.ex1;

import java.util.concurrent.atomic.AtomicInteger;

public class ContadorC {

    private AtomicInteger contador;

    public ContadorC() {
        contador = new AtomicInteger(0);
    }

    public void increment() {
        contador.incrementAndGet();
    }

    public int getCount() {
        return contador.get();
    }

}
