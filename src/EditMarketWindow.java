import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditMarketWindow extends JFrame {
    JComboBox<Product> productbox, stockbox;
    JButton back, buy, update;
    JTextField amount, price;
    Market market;
    JLabel balance, stock, wholesale, retail;
    MarketWindow window;

    EditMarketWindow(MarketWindow window){
        this.window = window;
        market = window.marketList.getSelectedValue();
        setSize(460,520);
        setTitle("Market:" + market.name);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        add(topPanel,BorderLayout.NORTH);
        back = new JButton("Back");
        topPanel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MarketWindow();
            }
        });

        JPanel mainPanel = new JPanel(new GridLayout(10, 2, 10, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        mainPanel.add(new JLabel("Balance:"));
        balance = new JLabel();
        mainPanel.add(balance);

        mainPanel.add(new JLabel("Factory Product:"));
        productbox = new JComboBox<>();
        for (Factory factory : DataStore.factories){
            for (Product product : factory.products){
                if (product.amount > 0){
                    productbox.addItem(product);
                }
            }
        }
        mainPanel.add(productbox);

        mainPanel.add(new JLabel("Factory Stock:"));
        stock = new JLabel();
        mainPanel.add(stock);

        mainPanel.add(new JLabel("Wholesale Price:"));
        wholesale = new JLabel();
        mainPanel.add(wholesale);

        mainPanel.add(new JLabel("Amount:"));
        amount = new JTextField();
        mainPanel.add(amount);

        mainPanel.add(new JLabel(""));
        buy = new JButton("Buy");
        mainPanel.add(buy);

        mainPanel.add(new JLabel("Market Stock:"));
        stockbox = new JComboBox<>();
        for (Product item : market.stock){
            stockbox.addItem(item);
        }
        mainPanel.add(stockbox);

        mainPanel.add(new JLabel("Retail Price:"));
        retail = new JLabel();
        mainPanel.add(retail);

        mainPanel.add(new JLabel("New Price:"));
        price = new JTextField();
        mainPanel.add(price);

        mainPanel.add(new JLabel(""));
        update = new JButton("Update Price");
        mainPanel.add(update);

        add(mainPanel, BorderLayout.CENTER);

        productbox.addActionListener(e -> refreshLabels());
        stockbox.addActionListener(e -> refreshLabels());
        refreshLabels();

        EditMarketListener listener = new EditMarketListener(this);
        buy.addActionListener(listener);
        update.addActionListener(listener);

        setVisible(true);
    }

    void refreshLabels(){
        balance.setText(String.valueOf(market.balance));
        Product product = (Product) productbox.getSelectedItem();
        stock.setText(product == null ? "-" : String.valueOf(product.amount));
        wholesale.setText(product == null ? "-" : String.valueOf(product.price));
        Product item = (Product) stockbox.getSelectedItem();
        retail.setText(item == null ? "-" : item.price + " (" + item.amount + " in stock)");
    }
}
