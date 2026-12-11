package ru.beletskiy.zorina.pr03.swing;

import java.awt.Container;
import java.util.function.Supplier;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

final class SwingApp {
    private SwingApp() {}

    static void open(String title, Supplier<? extends Container> content) {
        SwingUtilities.invokeLater(() -> show(title, content.get()));
    }

    static JFrame show(String title, Container content) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setContentPane(content);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
        return frame;
    }
}
