package atividade8;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro com Abas");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();

        //Aba 1
        JPanel painel1 = new JPanel();
        painel1.setLayout(new GridLayout(2, 2));

        painel1.add(new JLabel("Nome:"));
        JTextField textoNome = new JTextField();
        painel1.add(textoNome);

        painel1.add(new JLabel("Idade:"));
        JTextField textoIdade = new JTextField();
        painel1.add(textoIdade);

        abas.addTab("Dados Pessoais", painel1);

        //Aba 2
        JPanel painel2 = new JPanel();
        painel2.setLayout(new GridLayout(2, 2));

        painel2.add(new JLabel("Rua:"));
        JTextField textoRua = new JTextField();
        painel2.add(textoRua);

        painel2.add(new JLabel("Cidade:"));
        JTextField textoCidade = new JTextField();
        painel2.add(textoCidade);

        abas.addTab("Endereço", painel2);

        //Aba 3
        JPanel painel3 = new JPanel();
        painel3.setLayout(new BorderLayout());

        JTextArea resumo = new JTextArea();
        resumo.setEditable(false);
        painel3.add(new JScrollPane(resumo), BorderLayout.CENTER);

        JButton botaoMostrar = new JButton("Mostrar Resumo");
        painel3.add(botaoMostrar, BorderLayout.SOUTH);

        botaoMostrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String texto = "Nome: " + textoNome.getText() + "\nIdade: " + textoIdade.getText() + "\nRua: " + textoRua.getText() + "\nCidade: " + textoCidade.getText();
                resumo.setText(texto);
            }
        });

        abas.addTab("Resumo", painel3);
        frame.add(abas);

        frame.setVisible(true);
    }
}
