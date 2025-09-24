package Semana1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileFilter;

public class Exercicio2 {

    private JFrame frame;
    private JLabel labelNameImage;
    private JLabel labelImage;
    private JButton buttonLeft;
    private JButton buttonRight;
    private File[] files;
    private int i;
    private String path; // caminho da pasta

    public Exercicio2(String caminho) {
        this.path = caminho;

        frame = new JFrame("Images");
        labelNameImage = new JLabel("", SwingConstants.CENTER);
        labelImage = new JLabel("", SwingConstants.CENTER);
        buttonLeft = new JButton("<<");
        buttonRight = new JButton(">>");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addFrameContent();

        frame.setSize(300, 300);
    }

    public void open() {
        frame.setVisible(true);
    }

    private void addFrameContent() {
        frame.setLayout(new BorderLayout());
        frame.add(labelNameImage, BorderLayout.NORTH);
        frame.add(labelImage, BorderLayout.CENTER);
        frame.add(buttonLeft, BorderLayout.WEST);
        frame.add(buttonRight, BorderLayout.EAST);
        buttonLeft.addActionListener(new ListenerClassLeft());
        buttonRight.addActionListener(new ListenerClassRight());
        loadImages();
    }

    private void loadImages() {
        File folder = new File(path);

        if (!folder.exists() || !folder.isDirectory()) {
            labelNameImage.setText("Pasta inválida!");
            labelImage.setIcon(null);
            labelImage.setText("Não foi possível carregar imagens.");
            files = new File[0];
            return;
        }

        files = folder.listFiles(new FileFilter() {
            public boolean accept(File f) {
                String name = f.getName().toLowerCase();
                return f.isFile() && name.endsWith(".jpg");
            }
        });

        i = 0;
        if (files != null && files.length > 0) {
            showImage();
        } else {
            labelNameImage.setText(" ");
            labelImage.setIcon(null);
            labelImage.setText("Fim das imagens :(");
        }
    }

    private void showImage() {
        if (files == null || files.length == 0) return;

        String fileName = files[i].getName();
        ImageIcon icon = new ImageIcon(files[i].getAbsolutePath());
        labelImage.setIcon(icon);
        labelImage.setText("");
        labelNameImage.setText(fileName);
    }

    class ListenerClassRight implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (files == null || files.length == 0) return;

            if (i < files.length - 1) {
                i++;
                showImage();
            } else {
                labelImage.setIcon(null);
                labelImage.setText("Fim das imagens :(");
                labelNameImage.setText(" ");
            }
        }
    }

    class ListenerClassLeft implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (files == null || files.length == 0) return;

            if (i > 0) {
                i--;
                showImage();
            } else {
                labelImage.setIcon(null);
                labelImage.setText("Fim das imagens :(");
                labelNameImage.setText(" ");
            }
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            return;
        }
        Exercicio2 window = new Exercicio2(args[0]);
        window.open();
    }
}
