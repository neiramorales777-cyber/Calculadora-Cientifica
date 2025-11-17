package com.example.prueba1.prueba1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculadoraCientifica extends JFrame implements ActionListener {

    private JTextField display;
    private double valor1 = 0, valor2 = 0;
    private String operacion = "";

    public CalculadoraCientifica() {
        setTitle("Calculadora Científica");
        setSize(400, 500);
        setLayout(new BorderLayout());
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 26));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 5, 5));

        String botones[] = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "sin", "cos", "tan", "√",
            "x²", "log", "C", "%",

        };

        for (String texto : botones) {
            JButton btn = new JButton(texto);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (comando.matches("[0-9.]")) {
            display.setText(display.getText() + comando);
        }
        else if (comando.equals("C")) {
            display.setText("");
            valor1 = valor2 = 0;
            operacion = "";
        }
        else if (comando.equals("sin")) {
            display.setText("" + Math.sin(Math.toRadians(Double.parseDouble(display.getText()))));
        }
        else if (comando.equals("cos")) {
            display.setText("" + Math.cos(Math.toRadians(Double.parseDouble(display.getText()))));
        }
        else if (comando.equals("tan")) {
            display.setText("" + Math.tan(Math.toRadians(Double.parseDouble(display.getText()))));
        }
        else if (comando.equals("√")) {
            display.setText("" + Math.sqrt(Double.parseDouble(display.getText())));
        }
        else if (comando.equals("x²")) {
            double n = Double.parseDouble(display.getText());
            display.setText("" + (n * n));
        }
        else if (comando.equals("log")) {
            display.setText("" + Math.log10(Double.parseDouble(display.getText())));
        }
        else if (comando.equals("%")) {
            display.setText("" + (Double.parseDouble(display.getText()) / 100));
        }
        else if (comando.equals("=")) {
            valor2 = Double.parseDouble(display.getText());
            switch (operacion) {
                case "+" -> display.setText("" + (valor1 + valor2));
                case "-" -> display.setText("" + (valor1 - valor2));
                case "*" -> display.setText("" + (valor1 * valor2));
                case "/" -> display.setText(valor2 != 0 ? "" + (valor1 / valor2) : "Error");
            }
        }
        else {  
            valor1 = Double.parseDouble(display.getText());
            operacion = comando;
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculadoraCientifica();
    }
}
