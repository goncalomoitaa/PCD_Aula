package Semana4.ex2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Balanca {

    private double total;
    private int num;
    private JFrame frame;
    private JTextField textField;
    private JButton button;
    private Ourives o;
    private Escavadora e;

    public Balanca(JTextField textField) {
        this.total = 0.0;
        this.num = 0;
        frame = new JFrame("Lingotes de ouro");
        button = new JButton("Stop");
        this.textField = textField;
        addFrameContent();
        frame.pack();
    }

    public void open() {
        frame.setVisible(true);
    }

    private void addFrameContent() {
        frame.setLayout(new GridLayout(2,1));
        frame.add(textField);
        frame.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acabar();
            }
        });
    }

    public void setThreads(Escavadora escavadora, Ourives ourives) {
        this.e = escavadora;
        this.o = ourives;
    }

    private void acabar() {
        o.interrupt();
        e.interrupt();
    }

    public void setNum() {
        this.num += 1;
    }

    public int getNum() {
        return this.num;
    }

    public synchronized void put(double valor) throws InterruptedException {
        while(total > 12.5) {
            wait();
        }
        total += valor;
        textField.setText(String.format("%.2f", total));
        notifyAll();
    }

    public synchronized double get() throws InterruptedException {
        while(total < 12.5) {
            wait();
        }
        total -= 12.5;
        textField.setText(String.format("%.2f", total));
        notifyAll();
        return num;
    }

    public static void main(String[] args) {
        Balanca b = new Balanca(new JTextField("0.00"));
        b.open();
        Ourives ourives = new Ourives(b);
        Escavadora escavadora = new Escavadora(b);
        b.setThreads(escavadora, ourives);
        ourives.start();
        escavadora.start();
    }

}
