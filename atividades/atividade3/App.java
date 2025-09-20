package atividade3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Entrada de nome");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);

        JButton botaoSaudar = new JButton("Saudar");

        String nome = JOptionPane.showInputDialog(null, "Digite seu nome:");
        
        botaoSaudar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Olá, " + nome + "!");
            }
        });
            
        frame.add(botaoSaudar);
        frame.setVisible(true);

    }
}
