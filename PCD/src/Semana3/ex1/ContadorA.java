package Semana3.ex1;

public class ContadorA {

    private int count;

    public ContadorA() {
        count = 0;
    }

    public synchronized void increment() { //usa-se synchronized quando duas ou mais threads acessam o mesmo valor ao mesmo tempo, pois caso fizerem isso juntas, uma atualização pode ser perdida
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
