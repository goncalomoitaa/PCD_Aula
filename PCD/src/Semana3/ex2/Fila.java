package Semana3.ex2;

class Fila {

    private int[] elementos;
    private int inicio;
    private int fim;
    private int tamanho;

    public Fila(int tamanho) {
        this.tamanho = tamanho;
        elementos = new int[tamanho];
        inicio = 0;
        fim = 0;
    }

    public synchronized boolean empty() {
        return inicio == fim;
    }

    public synchronized int peek() {
        if (empty())
            throw new IllegalStateException("Fila está vazia");
        return elementos[inicio];
    }

    public synchronized int poll() {
        if (empty())
            throw new IllegalStateException("Fila está vazia");
        int valor = elementos[inicio];
        elementos[inicio] = 0; // limpar
        inicio = (inicio + 1) % tamanho;
        return valor;
    }

    public synchronized void offer(int element) {
        // Detecta fila cheia
        if ((fim + 1) % tamanho == inicio) {
            throw new IllegalStateException("Fila cheia");
        }
        elementos[fim] = element;
        System.out.println(Thread.currentThread().getName() + " adicionou: " + element + " em fim=" + fim);
        fim = (fim + 1) % tamanho;
    }

    public synchronized int size() {
        return (fim - inicio + tamanho) % tamanho;
    }

    @Override
    public synchronized String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        int s = size();
        for (int i = 0; i < s; i++) {
            int index = (inicio + i) % tamanho;
            sb.append(elementos[index]);
            if (i < s - 1) sb.append(", ");
        }
        sb.append(" ]");
        return sb.toString();
    }
}
