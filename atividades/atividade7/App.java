package atividade7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculadora Básica");
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 2));
        frame.setLocationRelativeTo(null);

        JTextField num1 = new JTextField();
        JTextField num2 = new JTextField();

        JButton botaoSomar = new JButton("Somar");
        JButton botaoSubtrair = new JButton("Subtrair");

        JLabel resultado = new JLabel("Resultado: ");

        botaoSomar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            try {
                int n1 = Integer.parseInt(num1.getText());
                int n2 = Integer.parseInt(num2.getText());
                resultado.setText("Resultado: " + (n1 + n2));
            } catch (Exception ex) {
                resultado.setText("Digite números válidos!");
            }
        }
        });

        botaoSubtrair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e ) {
            try {
                int n1 = Integer.parseInt(num1.getText());
                int n2 = Integer.parseInt(num2.getText());
                resultado.setText("Resultado: " + (n1 - n2));
            } catch (Exception ex) {
                resultado.setText("Digite números válidos!");
            }
        }
        });
        
        frame.add(num1);
        frame.add(num2);
        frame.add(botaoSomar);
        frame.add(botaoSubtrair);
        frame.add(resultado);

        frame.setVisible(true);
    }
}

