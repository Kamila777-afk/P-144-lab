package com.mybank.gui;

import com.mybank.domain.Bank;
import com.mybank.domain.Customer;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class SWINGdemo extends JFrame {

private JComboBox<String> customerComboBox;
private JTextArea infoArea;

public SWINGdemo() {
    // Налаштування вікна
    setTitle("Bank Customers");
    setSize(400, 300);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    // Верхня панель з вибором
    JPanel topPanel = new JPanel();
    topPanel.add(new JLabel("Select Customer:"));
    
    customerComboBox = new JComboBox<>();
    // Заповнюємо список клієнтами з нашої бібліотеки MyBank
    for (int i = 0; i < Bank.getNumberOfCustomers(); i++) {
        Customer c = Bank.getCustomer(i);
        customerComboBox.addItem(c.getFirstName() + " " + c.getLastName());
    }
    topPanel.add(customerComboBox);

    JButton showButton = new JButton("Show");
    topPanel.add(showButton);

    add(topPanel, BorderLayout.NORTH);

    // Текстова область для виведення інформації
    infoArea = new JTextArea();
    infoArea.setEditable(false);
    add(new JScrollPane(infoArea), BorderLayout.CENTER);

    // Дія при натисканні на кнопку Show
    showButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int index = customerComboBox.getSelectedIndex();
            if (index >= 0) {
                Customer c = Bank.getCustomer(index);
                StringBuilder sb = new StringBuilder();
                sb.append("Customer: ").append(c.getFirstName()).append(" ").append(c.getLastName()).append("\n\n");
                sb.append("Accounts:\n");
                for (int i = 0; i < c.getNumberOfAccounts(); i++) {
                    sb.append("- Account Balance: ").append(c.getAccount(i).getBalance()).append("\n");
                }
                infoArea.setText(sb.toString());
            }
        }
    });
}

public static void main(String[] args) {
    // Запуск вікна у потоці подій Swing
    SwingUtilities.invokeLater(new Runnable() {
        public void run() {
            new SWINGdemo().setVisible(true);
        }
    });
}
}