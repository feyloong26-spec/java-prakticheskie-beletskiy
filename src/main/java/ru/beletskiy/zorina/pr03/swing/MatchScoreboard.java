package ru.beletskiy.zorina.pr03.swing;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class MatchScoreboard {
    private static final String MILAN = "AC Milan";
    private static final String MADRID = "Real Madrid";

    private int milanGoals;
    private int madridGoals;
    private final JLabel result = new JLabel("Result: 0 X 0");
    private final JLabel lastScorer = new JLabel("Last Scorer: N/A");
    private final JLabel winner = new JLabel("Winner: DRAW");

    JPanel createPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JButton milan = new JButton(MILAN);
        JButton madrid = new JButton(MADRID);
        milan.addActionListener(event -> score(true));
        madrid.addActionListener(event -> score(false));
        panel.add(milan);
        panel.add(madrid);
        panel.add(result);
        panel.add(lastScorer);
        panel.add(winner);
        return panel;
    }

    private void score(boolean milan) {
        if (milan) {
            milanGoals++;
        } else {
            madridGoals++;
        }
        String leadingTeam = "DRAW";
        if (milanGoals > madridGoals) {
            leadingTeam = MILAN;
        } else if (madridGoals > milanGoals) {
            leadingTeam = MADRID;
        }
        result.setText("Result: " + milanGoals + " X " + madridGoals);
        lastScorer.setText("Last Scorer: " + (milan ? MILAN : MADRID));
        winner.setText("Winner: " + leadingTeam);
    }

    public static void main(String[] args) {
        SwingApp.open("AC Milan — Real Madrid", new MatchScoreboard()::createPanel);
    }
}
