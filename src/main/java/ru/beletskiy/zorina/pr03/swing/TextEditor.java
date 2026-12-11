package ru.beletskiy.zorina.pr03.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public final class TextEditor {
    private final JTextArea text = new JTextArea(8, 36);

    private JMenuItem item(String label, Runnable command) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(event -> command.run());
        return item;
    }

    JMenuBar createMenu(Runnable exit) {
        JMenu file = new JMenu("Файл");
        file.add(item("Сохранить", this::save));
        file.add(item("Выйти", exit));

        JMenu edit = new JMenu("Правка");
        edit.add(item("Копировать", text::copy));
        edit.add(item("Вырезать", text::cut));
        edit.add(item("Вставить", text::paste));

        JMenu help = new JMenu("Справка");
        help.add(item("О программе", () -> JOptionPane.showMessageDialog(text,
                "Текстовый редактор Swing. Введите текст и сохраните его через меню «Файл».")));

        JMenuBar menu = new JMenuBar();
        menu.add(file);
        menu.add(edit);
        menu.add(help);
        return menu;
    }

    JPanel createPanel() {
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEADING));
        JButton save = new JButton("Сохранить");
        save.addActionListener(event -> save());
        JButton clear = new JButton("Очистить");
        clear.addActionListener(event -> text.setText(""));
        buttons.add(save);
        buttons.add(clear);

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.add(buttons, BorderLayout.NORTH);
        panel.add(new JScrollPane(text), BorderLayout.CENTER);
        return panel;
    }

    private void save() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(text) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path path = chooser.getSelectedFile().toPath();
        if (Files.exists(path) && JOptionPane.showConfirmDialog(text, "Заменить файл?",
                "Сохранение", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            writeTo(path);
        } catch (IOException exception) {
            JOptionPane.showMessageDialog(text, exception.getMessage(), "Ошибка записи", JOptionPane.ERROR_MESSAGE);
        }
    }

    void writeTo(Path path) throws IOException {
        Files.writeString(path, text.getText(), StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TextEditor editor = new TextEditor();
            JFrame frame = new JFrame("Текстовый редактор");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setJMenuBar(editor.createMenu(frame::dispose));
            frame.setContentPane(editor.createPanel());
            frame.pack();
            frame.setLocationByPlatform(true);
            frame.setVisible(true);
        });
    }
}
