package Semana3.ex1;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ContadorB {

    private int count;
    private Lock lock = new ReentrantLock();

    public ContadorB() {
        count = 0;
    }

    public void increment() { //usa-se synchronized quando duas ou mais threads acessam o mesmo valor ao mesmo tempo, pois caso fizerem isso juntas, uma atualização pode ser perdida
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }
}
