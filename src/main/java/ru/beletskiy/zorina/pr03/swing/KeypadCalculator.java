package ru.beletskiy.zorina.pr03.swing;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public final class KeypadCalculator {
    static final class Model {
        private String display = "0";
        private BigDecimal first;
        private String operation;
        private boolean newNumber;

        String press(String key) {
            if (key.equals("=")) {
                if (operation != null && !newNumber) {
                    evaluate();
                }
            } else if ("+-*/".contains(key)) {
                selectOperation(key);
            } else {
                enterDigit(key);
            }
            return display;
        }

        private void selectOperation(String key) {
            if (display.equals("Ошибка")) {
                return;
            }
            if (operation != null && !newNumber) {
                evaluate();
                if (display.equals("Ошибка")) {
                    return;
                }
            }
            first = Arithmetic.number(display);
            operation = key;
            newNumber = true;
        }

        private void enterDigit(String key) {
            if (newNumber) {
                display = "0";
                newNumber = false;
            }
            if (key.equals(".")) {
                if (!display.contains(".")) {
                    display += ".";
                }
            } else {
                display = display.equals("0") ? key : display + key;
            }
        }

        private void evaluate() {
            try {
                display = Arithmetic.display(Arithmetic.calculate(first, Arithmetic.number(display), operation));
            } catch (ArithmeticException exception) {
                display = "Ошибка";
            }
            operation = null;
            newNumber = true;
        }
    }

    static JPanel createPanel() {
        Model model = new Model();
        JTextField display = new JTextField("0", 16);
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);

        JPanel keys = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] symbols = {"7", "8", "9", "/", "4", "5", "6", "*",
                "1", "2", "3", "-", "0", ".", "=", "+"};
        for (String symbol : symbols) {
            JButton button = new JButton(symbol);
            button.addActionListener(event -> display.setText(model.press(symbol)));
            keys.add(button);
        }

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(display, BorderLayout.NORTH);
        panel.add(keys, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingApp.open("Калькулятор", KeypadCalculator::createPanel);
    }
}
