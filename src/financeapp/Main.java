package financeapp;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Pracenje licnih finansija"); [cite: 215]
        frame.setContentPane(new FinanceTrackerForm().getMainPanel()); [cite: 215]
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); [cite: 216]
        frame.setSize(700, 550); [cite: 216]
        frame.setVisible(true); [cite: 217]
    }
}