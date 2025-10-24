import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class ExpenseTracker extends JFrame implements ActionListener {

    private JComboBox<String> cmbCategory;
    private JTextField txtDescription, txtAmount;
    private JButton btnAdd, btnDelete, btnClear, btnTotal;
    private JTable table;
    private DefaultTableModel model;

    public ExpenseTracker() {
        setTitle("Expense Tracker");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Expense"));

        formPanel.add(new JLabel("Category:"));
        cmbCategory = new JComboBox<>(new String[]{"Food", "Travel", "Shopping", "Others"});
        formPanel.add(cmbCategory);

        formPanel.add(new JLabel("Description:"));
        txtDescription = new JTextField();
        formPanel.add(txtDescription);

        formPanel.add(new JLabel("Amount:"));
        txtAmount = new JTextField();
        formPanel.add(txtAmount);

        btnAdd = new JButton("Add");
        btnAdd.addActionListener(this);
        formPanel.add(btnAdd);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        formPanel.add(btnClear);

        model = new DefaultTableModel(new String[]{"Category", "Description", "Amount"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel bottomPanel = new JPanel();
        btnDelete = new JButton("Delete Selected");
        btnDelete.addActionListener(this);
        btnTotal = new JButton("Show Total");
        btnTotal.addActionListener(this);

        bottomPanel.add(btnDelete);
        bottomPanel.add(btnTotal);

        add(formPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd) {
            if (txtDescription.getText().isEmpty() || txtAmount.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
                return;
            }

            String[] data = {
                    cmbCategory.getSelectedItem().toString(),
                    txtDescription.getText(),
                    txtAmount.getText()
            };
            model.addRow(data);
            clearFields();
        }

        if (e.getSource() == btnDelete) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete");
            }
        }

        if (e.getSource() == btnTotal) {
            double total = 0;
            for (int i = 0; i < model.getRowCount(); i++) {
                total += Double.parseDouble(model.getValueAt(i, 2).toString());
            }
            JOptionPane.showMessageDialog(this, "Total Expense: " + total);
        }

        if (e.getSource() == btnClear) {
            clearFields();
        }
    }

    private void clearFields() {
        txtDescription.setText("");
        txtAmount.setText("");
    }

    public static void main(String[] args) {
        new ExpenseTracker();
    }
}
