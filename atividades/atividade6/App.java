package atividade6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Login de usuário");
        frame.setSize(300, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);

        JLabel labelUsuario = new JLabel("Usuário:");
        JTextField campoUsuario = new JTextField(15);

        JLabel labelSenha = new JLabel("Senha:");
        JPasswordField campoSenha = new JPasswordField(15);

        JButton botaoEntrar = new JButton("Entrar");
        botaoEntrar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {

        String usuario = campoUsuario.getText();
        String senha = new String(campoSenha.getPassword());

            if (usuario.equals("admin") && senha.equals("1234")) {
                JOptionPane.showMessageDialog(frame, "Login realizado com sucesso");
            } else {
                JOptionPane.showMessageDialog(frame, "Usuário ou senha incorretos");
            } 
        }

        });

        frame.add(labelUsuario);
        frame.add(campoUsuario);
        frame.add(labelSenha);
        frame.add(campoSenha);
        frame.add(botaoEntrar);

        frame.setVisible(true);
    }
}
