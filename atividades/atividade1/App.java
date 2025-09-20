package atividade1;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        JFrame janela  = new JFrame("Bem-vindo ao Swing");
        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        JLabel label = new JLabel("Olá mundo gráfico");
        label.setVisible(true);
        janela.add(label);

    }
}
