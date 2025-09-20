package atividade10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Barra de Progresso");
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setPreferredSize(new Dimension(300, 30));
        progressBar.setStringPainted(true);

        JButton botaoCarregar = new JButton("Carregar");

        botaoCarregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Timer timer = new Timer(50, new ActionListener() {
                    int valor = 0;
                    public void actionPerformed(ActionEvent evt) {
                        progressBar.setValue(valor);
                        valor++;
                        if (valor > 100) {
                            ((Timer) evt.getSource()).stop(); // para o timer
                            JOptionPane.showMessageDialog(frame, "Processo concluído!");
                        }
                    }
                });
                timer.start();
            }
        });

        frame.add(progressBar);
        frame.add(botaoCarregar);

        frame.setVisible(true);
    }
}
