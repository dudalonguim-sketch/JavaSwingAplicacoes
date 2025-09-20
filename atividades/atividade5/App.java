package atividade5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Seleção de curso");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);

        JRadioButton r1 = new JRadioButton("Ciência da Computação");
        JRadioButton r2 = new JRadioButton("Medicina veterinária");
        JRadioButton r3 = new JRadioButton("Biomedicina");

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(r1);
        grupo.add(r2);
        grupo.add(r3);

        JButton botaoConf = new JButton("Mostrar Seleção");
        botaoConf.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

            String escolhido = null;
            if (r1.isSelected()) {
                escolhido = r1.getText(); 
            }

            else if (r2.isSelected()) { 
                escolhido = r2.getText(); 
            }

            else if (r3.isSelected()) {
                escolhido = r3.getText();
            }

            if (escolhido != null) {
                JOptionPane.showMessageDialog(frame, "Curso selecionado: " + escolhido);
            }

            else {
                JOptionPane.showMessageDialog(frame, "Nenhum curso selecionado");
            }
            }
        });
            
        frame.add(r1);
        frame.add(r2);
        frame.add(r3);
        frame.add(botaoConf);

        frame.setVisible(true);
    }
}

