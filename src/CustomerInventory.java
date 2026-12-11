import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerInventory extends JFrame {
    JButton back;
    JTextArea inventory;

    CustomerInventory(EditCustomerWindow window) {
        Customer customer = window.customer;
        setSize(400, 400);
        setTitle("Inventory-Customer:" + customer.name);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        topPanel.add(back);
        add(topPanel, BorderLayout.NORTH);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new EditCustomerWindow(window.window);
            }
        });

        JPanel infoPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        infoPanel.add(new JLabel("Name: " + customer.name));
        infoPanel.add(new JLabel("Balance: " + customer.balance));

        inventory = new JTextArea();
        inventory.setEditable(false);
        if (customer.products.isEmpty()){
            inventory.setText("No products yet.");
        }
        for (Product p : customer.products) {
            inventory.append(p + ": " + p.amount + "\n");
        }
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder("Inventory:"));
        listPanel.add(new JScrollPane(inventory), BorderLayout.CENTER);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(infoPanel, BorderLayout.NORTH);
        mainPanel.add(listPanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}
