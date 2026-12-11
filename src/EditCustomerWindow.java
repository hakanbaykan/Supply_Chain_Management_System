import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditCustomerWindow extends JFrame {
    JLabel name,balance;
    JButton shop,inventory,back;
    CustomerWindow window;
    Customer customer;
    EditCustomerWindow(CustomerWindow window){
        this.window = window;
        customer = (Customer) window.customerList.getSelectedValue();
        setTitle("Customer:"+customer.name);
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        backPanel.add(back);
        add(backPanel,BorderLayout.NORTH);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                CustomerWindow window1 = new CustomerWindow();
            }
        });

        JPanel mainPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        namePanel.add(new JLabel("Name:"));
        name = new JLabel(customer.name);
        namePanel.add(name);
        mainPanel.add(namePanel);

        JPanel balancePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        balancePanel.add(new JLabel("Balance:"));
        balance = new JLabel(String.valueOf(customer.balance));
        balancePanel.add(balance);
        mainPanel.add(balancePanel);


        mainPanel.add(new JPanel());
        JPanel shopPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        shop = new JButton("Shop");
        shopPanel.add(shop);
        mainPanel.add(shopPanel);

        JPanel inventoryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        inventory = new JButton("View Inventory");
        inventoryPanel.add(inventory);
        mainPanel.add(inventoryPanel);

        add(mainPanel, BorderLayout.CENTER);

        EditCustomerListener listener = new EditCustomerListener(this);
        shop.addActionListener(listener);
        inventory.addActionListener(listener);


        setVisible(true);
    }





}
