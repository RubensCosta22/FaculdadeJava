package com.mycompany.cadastroapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroApp extends JFrame {
    private JTextField nomeField, idadeField, profissaoField;
    private JButton cadastrarBtn, limparBtn;

    public CadastroApp() {
        setTitle("Cadastro");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Nome:"));
        nomeField = new JTextField();
        add(nomeField);

        add(new JLabel("Idade:"));
        idadeField = new JTextField();
        add(idadeField);

        add(new JLabel("Profissão:"));
        profissaoField = new JTextField();
        add(profissaoField);

        cadastrarBtn = new JButton("Cadastrar");
        limparBtn = new JButton("Limpar");

        add(cadastrarBtn);
        add(limparBtn);

        cadastrarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = nomeField.getText();
                String idade = idadeField.getText();
                String profissao = profissaoField.getText();

                // Janela nova com as informações
                JOptionPane.showMessageDialog(null, "Nome: " + nome + "\nIdade: " + idade + "\nProfissão: " + profissao, "Dados Cadastrados", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        limparBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nomeField.setText("");
                idadeField.setText("");
                profissaoField.setText("");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CadastroApp();
    }
}
