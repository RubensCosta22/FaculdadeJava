package com.mycompany.imccalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IMCCalculator extends JFrame {
    private JTextField alturaField, pesoField;
    private JButton calcularBtn;
    private JLabel resultadoLabel;

    public IMCCalculator() {
        setTitle("Calculadora de IMC");
        setSize(300, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("Altura (m):"));
        alturaField = new JTextField();
        add(alturaField);

        add(new JLabel("Peso (Kg):"));
        pesoField = new JTextField();
        add(pesoField);

        calcularBtn = new JButton("Calcular IMC");
        add(calcularBtn);

        resultadoLabel = new JLabel("");
        add(resultadoLabel);

        calcularBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double altura = Double.parseDouble(alturaField.getText());
                    double peso = Double.parseDouble(pesoField.getText());
                    double imc = peso / (altura * altura);

                    String classificacao;

                    if (imc < 18.5) {
                        classificacao = "Baixo peso";
                    } else if (imc < 25) {
                        classificacao = "Normal";
                    } else if (imc < 30) {
                        classificacao = "Sobrepeso";
                    } else {
                        classificacao = "Obesidade";
                    }

                    resultadoLabel.setText(String.format("IMC: %.2f - %s", imc, classificacao));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, insira números válidos para altura e peso.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new IMCCalculator();
    }
}
