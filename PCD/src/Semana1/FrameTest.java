package Semana1;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class FrameTest {
	private JFrame frame;

	public FrameTest() {
		frame = new JFrame("Hello");
		
		// para que o botao de fechar a janela termine a aplicacao
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		
		addFrameContent();
		
		// para que a janela se redimensione de forma a ter todo o seu conteudo visivel
		frame.pack();
	}

	public void open() {
		// para abrir a janela (torna-la visivel)
		frame.setVisible(true);
	}

	private void addFrameContent() {
		/* para organizar o conteudo em grelha (linhas x colunas)
		se um dos valores for zero, o numero de linhas ou colunas (respetivamente) fica indefinido,
		e estas sao acrescentadas automaticamente */
		frame.setLayout(new GridLayout(4,2));
		JLabel label1 = new JLabel("title");
		frame.add(label1);
		JTextField text1 = new JTextField();
		frame.add(text1);
		JLabel label2 = new JLabel("width");
		frame.add(label2);
		JTextField text2 = new JTextField();
		frame.add(text2);
		JLabel label3 = new JLabel("height");
		frame.add(label3);
		JTextField text3 = new JTextField();
		frame.add(text3);
		JButton button = new JButton("update");
		JCheckBox check = new JCheckBox("center");
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				frame.setTitle(text1.getText());
				frame.setSize(Integer.parseInt(text2.getText()), Integer.parseInt(text3.getText()));
				Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
				if(check.isSelected())
					frame.setLocation(dimension.width/2 - frame.getWidth()/2, dimension.height/2 - frame.getHeight()/2);
			}
		});
		frame.add(button);
		frame.add(check);
	}

	public static void main(String[] args) {
		FrameTest window = new FrameTest();
		window.open();
	}
}
