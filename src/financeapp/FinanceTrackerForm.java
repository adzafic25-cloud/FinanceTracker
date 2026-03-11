package financeapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class FinanceTrackerForm {
    private JPanel mainPanel;
    private JTextField amountField;
    private JTextField descriptionField;
    private JComboBox<String> typeCombo;
    private JButton addButton;
    private JTable transactionTable;
    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;
    private TransactionManager manager;

    public FinanceTrackerForm() {
        manager = new TransactionManager(); [cite: 148]
        loadDataIntoTable(); [cite: 149]
        updateSummary(); [cite: 150]

        // Akcija na klik dugmeta "Dodaj"
        addButton.addActionListener(e -> {
            try {
                String type = (String) typeCombo.getSelectedItem(); [cite: 153]
                double amount = Double.parseDouble(amountField.getText()); [cite: 153]
                String description = descriptionField.getText(); [cite: 155]

                if (description.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Opis ne može biti prazan!"); [cite: 158]
                    return;
                }

                Transaction t = new Transaction(type, amount, description); [cite: 161]
                manager.addTransaction(t); [cite: 162]

                // Osvježi prikaz [cite: 163]
                loadDataIntoTable();
                updateSummary();

                // Očisti polja [cite: 171]
                amountField.setText("");
                descriptionField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Iznos mora biti broj!"); [cite: 174]
            }
        });
    }

    private void loadDataIntoTable() {
        ArrayList<Transaction> list = manager.getAllTransactions(); [cite: 177]
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Vrsta"); [cite: 179]
        model.addColumn("Iznos"); [cite: 180]
        model.addColumn("Opis"); [cite: 181]

        for (Transaction t : list) {
            model.addRow(new Object[]{t.getType(), t.getAmount(), t.getDescription()}); [cite: 183, 184, 185, 189]
        }
        transactionTable.setModel(model); [cite: 191]
    }

    private void updateSummary() {
        double income = manager.getTotalIncome(); [cite: 196]
        double expense = manager.getTotalExpense(); [cite: 197]
        double balance = income - expense; [cite: 198]

        incomeLabel.setText("Prihod: " + income); [cite: 200]
        expenseLabel.setText("Rashod: " + expense); [cite: 200]
        balanceLabel.setText("Saldo: " + balance); [cite: 200]
    }

    public JPanel getMainPanel() {
        return mainPanel; [cite: 202]
    }
}