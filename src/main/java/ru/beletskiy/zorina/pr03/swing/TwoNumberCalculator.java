package ru.beletskiy.zorina.pr03.swing;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public final class TwoNumberCalculator {
    static JPanel createPanel() {
        JTextField first = new JTextField(14);
        JTextField second = new JTextField(14);
        JLabel result = new JLabel("Результат: —");
        JPanel fields = new JPanel(new GridLayout(2, 2, 8, 8));
        fields.add(new JLabel("Первое число"));
        fields.add(first);
        fields.add(new JLabel("Второе число"));
        fields.add(second);

        JPanel operations = new JPanel(new GridLayout(1, 4, 5, 5));
        for (String operation : new String[]{"+", "-", "*", "/"}) {
            JButton button = new JButton(operation);
            button.addActionListener(new ActionListener() {
                @Override public void actionPerformed(ActionEvent event) {
                    try {
                        BigDecimal value = Arithmetic.calculate(
                                Arithmetic.number(first.getText()), Arithmetic.number(second.getText()), operation);
                        result.setText("Результат: " + Arithmetic.display(value));
                    } catch (NumberFormatException exception) {
                        result.setText("Введите два числа.");
                    } catch (ArithmeticException exception) {
                        result.setText("Деление на ноль.");
                    }
                }
            });
            operations.add(button);
        }

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(fields, BorderLayout.NORTH);
        panel.add(operations, BorderLayout.CENTER);
        panel.add(result, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingApp.open("Калькулятор двух чисел", TwoNumberCalculator::createPanel);
    }
}
