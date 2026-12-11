package ru.beletskiy.zorina.pr03.swing;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class CountryMenu {
    private enum Country {
        AUSTRALIA("Australia", "Австралия. Столица — Канберра."),
        CHINA("China", "Китай. Столица — Пекин."),
        ENGLAND("England", "Англия. Столица — Лондон."),
        RUSSIA("Russia", "Россия. Столица — Москва.");

        private final String name;
        private final String description;

        Country(String name, String description) {
            this.name = name;
            this.description = description;
        }

        @Override public String toString() {
            return name;
        }
    }

    static JPanel createPanel() {
        JComboBox<Country> choices = new JComboBox<>(Country.values());
        JLabel information = new JLabel(Country.AUSTRALIA.description);
        choices.addActionListener(event -> {
            if (choices.getSelectedItem() instanceof Country country) {
                information.setText(country.description);
            }
        });
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(choices, BorderLayout.NORTH);
        panel.add(information, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingApp.open("Выбор страны", CountryMenu::createPanel);
    }
}
