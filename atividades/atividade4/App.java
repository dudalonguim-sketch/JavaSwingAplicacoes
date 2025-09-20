package atividade4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Escolha de hobbies");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);

        JCheckBox ler = new JCheckBox("Ler");
        JCheckBox esportes = new JCheckBox("Esportes");
        JCheckBox musica = new JCheckBox("Música");

        JButton botaoSelec = new JButton("Mostrar Seleção");

        botaoSelec.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selecao = "Seus hobbies selecionados são:\n";
                boolean nenhumHobbie= true;

                if (ler.isSelected()) {
                    selecao += "Ler\n";
                    nenhumHobbie = false;
                }
                if (esportes.isSelected()) {
                    selecao += "Esportes\n";
                    nenhumHobbie = false;
                }
                if (musica.isSelected()) {
                    selecao += "Música";
                    nenhumHobbie = false;
                }

                if (nenhumHobbie) {
                    selecao = "Nenhum hobby selecionado.";
                }

                JOptionPane.showMessageDialog(frame, selecao);
            }
        });

        frame.add(ler);
        frame.add(esportes);
        frame.add(musica);
        frame.add(botaoSelec);

        frame.setVisible(true);
    }
}

