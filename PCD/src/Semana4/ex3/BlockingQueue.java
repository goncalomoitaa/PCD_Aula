package Semana4.ex3;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue <T> {

    private Queue<T> queue = new LinkedList<T>();
    private int maxSize;

    public BlockingQueue() {
        this.maxSize = 0;
    }

    public BlockingQueue(int maxSize) {
        if (maxSize < 1) {
            throw new IllegalArgumentException("maxSize must be greater than 0");
        }
        this.maxSize = maxSize;
    }

    public synchronized void put(T t) throws InterruptedException {
        while (maxSize > 0 && size() >= maxSize) {
            System.out.println("esta cheio");
            wait();
        }
        queue.add(t);
        notifyAll();
    }

    public synchronized T take() throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println("esta vazio");
            wait();
        }
        T t = queue.remove();
        notifyAll();
        return t;
    }

    public int size() {
        return queue.size();
    }

    public synchronized void clear() {
        queue.clear();
        notifyAll();
    }

    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new BlockingQueue<>(3);

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    System.out.println(Thread.currentThread().getName() + " -> produzindo: " + i);
                    queue.put(i);
                    Thread.sleep(200); //por um tempo a dormir pq se não tivesse podia nao aparecer o output de cheio e vazio com a rapidez
                } catch (InterruptedException e) {
                    break;
                }
            }
        }, "Produtor");

        Thread consumer = new Thread(() -> {
            while (true) {
                try {
                    int val = queue.take();
                    System.out.println(Thread.currentThread().getName() + " -> consumindo: " + val);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }, "Consumidor");

        producer.start();
        consumer.start();
    }
}
