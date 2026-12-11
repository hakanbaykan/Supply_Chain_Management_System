import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShoppingWindow extends JFrame {
    JComboBox<Market> marketbox;
    JComboBox<Product> productbox;
    JLabel balance, price, stock;
    JTextField amount;
    JButton buy, back;
    EditCustomerWindow window;

    ShoppingWindow(EditCustomerWindow window){
        this.window = window;
        setSize(500,420);
        setTitle("Shopping-Customer:" + window.customer.name);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        backPanel.add(back);
        add(backPanel, BorderLayout.NORTH);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new EditCustomerWindow(window.window);
            }
        });

        JPanel mainPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        mainPanel.add(new JLabel("Your Balance:"));
        balance = new JLabel();
        mainPanel.add(balance);

        mainPanel.add(new JLabel("Select Market:"));
        marketbox = new JComboBox<>();
        for (Market market : DataStore.markets){
            if (market.hasStock()){
                marketbox.addItem(market);
            }
        }
        mainPanel.add(marketbox);

        mainPanel.add(new JLabel("Select Product:"));
        productbox = new JComboBox<>();
        mainPanel.add(productbox);

        mainPanel.add(new JLabel("Price:"));
        price = new JLabel();
        mainPanel.add(price);

        mainPanel.add(new JLabel("Stock Amount:"));
        stock = new JLabel();
        mainPanel.add(stock);

        mainPanel.add(new JLabel("Amount:"));
        amount = new JTextField();
        mainPanel.add(amount);

        mainPanel.add(new JLabel());
        buy = new JButton("Buy");
        JPanel buyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buyPanel.add(buy);
        mainPanel.add(buyPanel);
        add(mainPanel, BorderLayout.CENTER);

        marketbox.addActionListener(e -> fillProducts());
        productbox.addActionListener(e -> refreshLabels());
        fillProducts();

        buy.addActionListener(new ShoppingListener(this));

        setVisible(true);
    }

    void fillProducts(){
        productbox.removeAllItems();
        Market market = (Market) marketbox.getSelectedItem();
        if (market != null){
            for (Product item : market.stock){
                if (item.amount > 0){
                    productbox.addItem(item);
                }
            }
        }
        refreshLabels();
    }

    void refreshLabels(){
        balance.setText(String.valueOf(window.customer.balance));
        Product item = (Product) productbox.getSelectedItem();
        price.setText(item == null ? "-" : String.valueOf(item.price));
        stock.setText(item == null ? "-" : String.valueOf(item.amount));
    }
}
