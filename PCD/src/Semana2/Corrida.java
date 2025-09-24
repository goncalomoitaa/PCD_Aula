package Semana2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Corrida {

    private JFrame frame;
    private JButton botao;
    private JTextField texto1;
    private JTextField texto2;
    private JTextField texto3;

    public Corrida() {
        frame = new JFrame("Corrida");
        texto1 = new JTextField("30", 3);
        texto2 = new JTextField("30", 3);
        texto3 = new JTextField("30", 3);
        botao = new JButton("Inicia");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        addFrameContent();
        frame.setSize(150, 150);
    }

    public void open() {
        frame.setVisible(true);
    }

    private void addFrameContent() {
        frame.setLayout(new FlowLayout());
        frame.add(texto1);
        frame.add(texto2);
        frame.add(texto3);
        frame.add(botao);
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciar();
            }
        });
    }

    private void iniciar() {
        Cavalo c1 = new Cavalo(1, texto1);
        Cavalo c2 = new Cavalo(2, texto2);
        Cavalo c3 = new Cavalo(3, texto3);
        c1.start();
        c2.start();
        c3.start();
    }

    public static void main(String[] args) {
        Corrida c = new Corrida();
        c.open();
    }
}
